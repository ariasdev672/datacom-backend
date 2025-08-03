package co.com.datacom.domain.usecase.supplyorder;

import co.com.datacom.domain.models.gateway.EmailGateway;
import co.com.datacom.domain.models.supplyplan.SupplyPlanItem;
import co.com.datacom.domain.models.supplyplan.gateway.SupplyPlanRepository;
import co.com.datacom.domain.models.shared.exceptions.BusinessException;
import co.com.datacom.domain.models.supplyorder.SupplyOrder;
import co.com.datacom.domain.models.supplyorder.SupplyOrderFactory;
import co.com.datacom.domain.models.supplyorder.SupplyOrderOperation;
import co.com.datacom.domain.models.supplyorder.SupplyOrderPlanItem;
import co.com.datacom.domain.models.supplyorder.gateway.SupplyOrderRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Optional;


@RequiredArgsConstructor
public class CreateSupplyOrderUseCase {
    private static final Logger log = LoggerFactory.getLogger(CreateSupplyOrderUseCase.class);
    private final SupplyOrderRepository repository;
    private final SupplyPlanRepository supplyPlanRepository;
    private final EmailGateway emailGateway;

    public void create(SupplyOrder supplyOrder){
        log.info("Validando solicitud de abastecimiento");
        SupplyOrder order = SupplyOrderFactory.create(supplyOrder);
        order = setAllocatedAmountToPlanItems(order);
        validateOrder(order);
        repository.createSupplyOrder(order);
        log.info("Orden de suministro creada con éxito: {}", supplyOrder.getId());
        sendMessage(supplyOrder);
        log.info("Email enviado a los aprobadores");
    }

    // Cambio de private a protected para permitir pruebas unitarias
    protected SupplyOrder setAllocatedAmountToPlanItems(SupplyOrder order) {
        BigDecimal orderTotal = SupplyOrderOperation.calculateOrderTotal().apply(order);
        List<SupplyOrderPlanItem> updatedPlanItems = new ArrayList<>();
        for (SupplyOrderPlanItem planItem : order.getPlanItems()) {
            BigDecimal allocated = SupplyOrderPlanItem.calculateAllocatedAmount(orderTotal, planItem.getPercentage());
            updatedPlanItems.add(planItem.toBuilder().allocatedAmount(allocated).build());
        }
        return order.toBuilder().planItems(updatedPlanItems).build();
    }

    private void validateOrder(SupplyOrder order){
        List<SupplyOrderPlanItem> planItems = order.getPlanItems();
        BigDecimal orderTotal = SupplyOrderOperation.calculateOrderTotal().apply(order);
        if(!isPlanItemsPercentValid(planItems)){
            log.info("La suma de los porcentajes de los items del plan debe ser exactamente 100%. Orden: {}", order.getId());
            throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
        }
        boolean isPlanItemValid = planItems.stream().anyMatch(planItem -> {
            try {
                return isValidPlanItem(planItem, orderTotal, order.getShippingAddress().getDeliveryDate());
            } catch (ParseException e) {
                e.printStackTrace();
                return false;
            }
        });
        if(!isPlanItemValid){
            throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
        }
        updatePlanItemBudgets(order);
        log.info("Orden validada correctamente!.");
    }

    private boolean isValidPlanItem(SupplyOrderPlanItem supplyOrderPlanItem, BigDecimal orderTotal, Calendar deliveryDate) throws ParseException {

        Optional<SupplyPlanItem> planItemOpt = supplyPlanRepository.findItemById(supplyOrderPlanItem.getPlanItemId());
        
        if(planItemOpt.isEmpty()){
            log.warn("El item del plan {} no existe.", supplyOrderPlanItem.getPlanItemId());
            return false;
        }
        SupplyPlanItem planItem = planItemOpt.get();
        BigDecimal planItemAmount = planItem.getTotalBudget();
        BigDecimal amount = orderTotal.multiply(BigDecimal.valueOf(supplyOrderPlanItem.getPercentage()))
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);

        if (amount.compareTo(planItemAmount) > 0) {
            log.warn("Fondos insuficientes en el item del plan {} para cubrir el costo de la orden.", planItem.getName());
            return false;
        }

        if(!planItem.isDateInValidPeriod(deliveryDate)){
            log.warn("El item del plan {} no está disponible en la fecha de entrega de la orden.", planItem.getName());
            return false;
        }

        return true;
    }

    private boolean isPlanItemsPercentValid(List<SupplyOrderPlanItem> planItems){
        double totalPercent = planItems.stream().map(planItem -> planItem.getPercentage())
                .reduce(0.0, (acumulador, porcentaje) -> acumulador + porcentaje);
        return totalPercent == 100;
    }

    private void updatePlanItemBudgets(SupplyOrder order){
        List<SupplyOrderPlanItem> planItems = order.getPlanItems();
        BigDecimal orderTotal = SupplyOrderOperation.calculateOrderTotal().apply(order);
        
        for(SupplyOrderPlanItem planItem : planItems){
            BigDecimal amount = orderTotal.multiply(BigDecimal.valueOf(planItem.getPercentage()))
                    .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
            supplyPlanRepository.updateItemUsedBudget(planItem.getPlanItemId(), amount);
        }
    }

    private void sendMessage(SupplyOrder supplyOrder){
        List<String> emailApprovals = new ArrayList<>();
        supplyOrder.getApprovers().forEach(approver -> {
            emailApprovals.add(approver.getEmail());
        });
        String message = "el usuario: "+ supplyOrder.getOwnerUserId() + " te ha agregado como aprobador en la Solicitud de Abastecimiento: "
                + supplyOrder.getDescription() + ", ingresa al sistema para aprobarla o para solicitar más información.";
        emailGateway.sendEmail(emailApprovals, "Solicitud de Abastecimiento No. "+supplyOrder.getId(), message);
    }
}
