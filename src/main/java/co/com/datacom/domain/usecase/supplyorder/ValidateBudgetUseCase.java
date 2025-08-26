package co.com.datacom.domain.usecase.supplyorder;

import co.com.datacom.domain.models.shared.exceptions.BusinessException;
import co.com.datacom.domain.models.supplyorder.SupplyOrderPlanItem;
import co.com.datacom.domain.models.supplyplan.SupplyPlanItem;
import co.com.datacom.domain.models.supplyplan.gateway.SupplyPlanRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.ParseException;
import java.util.Calendar;
import java.util.List;
import java.util.Optional;

public class ValidateBudgetUseCase {
    private static final Logger log = LoggerFactory.getLogger(ValidateBudgetUseCase.class);
    private final SupplyPlanRepository supplyPlanRepository;

    public ValidateBudgetUseCase(SupplyPlanRepository supplyPlanRepository) {
        this.supplyPlanRepository = supplyPlanRepository;
    }

    public void validate(BigDecimal amount, List<SupplyOrderPlanItem> planItems, Calendar deliveryDate){
        if (!isPlanItemsPercentValid(planItems)) {
            log.info("La suma de los porcentajes de los items del plan debe ser exactamente 100%.");
            throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
        }
        boolean isPlanItemValid = planItems.stream().anyMatch(planItem -> {
            try {
                return isValidPlanItem(planItem, amount, deliveryDate);
            } catch (ParseException e) {
                e.printStackTrace();
                return false;
            }
        });
        if (!isPlanItemValid) {
            throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
        }
    }

    private boolean isPlanItemsPercentValid(List<SupplyOrderPlanItem> planItems) {
        double totalPercent = planItems.stream().map(planItem -> planItem.getPercentage())
                .reduce(0.0, (acumulador, porcentaje) -> acumulador + porcentaje);
        return totalPercent == 100;
    }

    private boolean isValidPlanItem(SupplyOrderPlanItem supplyOrderPlanItem, BigDecimal orderTotal,
                                    Calendar deliveryDate) throws ParseException {

        Optional<SupplyPlanItem> planItemOpt = supplyPlanRepository.findItemById(supplyOrderPlanItem.getPlanItemId());

        if (planItemOpt.isEmpty()) {
            log.warn("El item del plan {} no existe.", supplyOrderPlanItem.getPlanItemId());
            return false;
        }
        SupplyPlanItem planItem = planItemOpt.get();
        BigDecimal planItemAmount = planItem.getTotalBudget(); // Usar availableBudget() si se quiere considerar lo usado
        BigDecimal amount = orderTotal.multiply(BigDecimal.valueOf(supplyOrderPlanItem.getPercentage()))
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);

        if (amount.compareTo(planItemAmount) > 0) {
            log.warn("Fondos insuficientes en el item del plan {} para cubrir el costo de la orden.",
                    planItem.getName());
            return false;
        }

        if (!planItem.isDateInValidPeriod(deliveryDate)) {
            log.warn("El item del plan {} no está disponible en la fecha de entrega de la orden.", planItem.getName());
            return false;
        }
        return true;
    }
}
