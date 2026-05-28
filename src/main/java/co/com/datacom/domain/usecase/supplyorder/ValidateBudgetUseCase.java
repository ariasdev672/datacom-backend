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

    public void validate(BigDecimal amount, List<SupplyOrderPlanItem> planItems, Calendar deliveryDate) {
        if (!isPlanItemsPercentValid(planItems)) {
            log.info("La suma de los porcentajes de los items del plan debe ser exactamente 100%.");
            throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
        }

        for (SupplyOrderPlanItem planItem : planItems) {
            try {
                isValidPlanItem(planItem, amount, deliveryDate);
            } catch (ParseException e) {
                log.error("Error al parsear fecha para validación de presupuesto", e);
                throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
            }
        }
    }

    private boolean isPlanItemsPercentValid(List<SupplyOrderPlanItem> planItems) {
        if (planItems == null || planItems.isEmpty()) {
            return false;
        }
        BigDecimal totalPercent = planItems.stream()
                .map(planItem -> BigDecimal.valueOf(planItem.getPercentage()))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // Usar compareTo con 100.00 para evitar problemas de precisión double
        return totalPercent.compareTo(new BigDecimal("100")) == 0;
    }

    private void isValidPlanItem(SupplyOrderPlanItem supplyOrderPlanItem, BigDecimal orderTotal,
            Calendar deliveryDate) throws ParseException {

        Optional<SupplyPlanItem> planItemOpt = supplyPlanRepository.findItemById(supplyOrderPlanItem.getPlanItemId());

        if (planItemOpt.isEmpty()) {
            log.warn("El item del plan {} no existe.", supplyOrderPlanItem.getPlanItemId());
            throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
        }
        SupplyPlanItem planItem = planItemOpt.get();
        BigDecimal planItemAmount = planItem.getAvailableBudget(); // ⭐ USAR AVAILABLE BUDGET

        BigDecimal amount = orderTotal.multiply(BigDecimal.valueOf(supplyOrderPlanItem.getPercentage()))
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);

        // if (amount.compareTo(planItemAmount) > 0) {
        // log.warn(
        // "FONDOS INSUFICIENTES: El item del plan '{}' (ID: {}) tiene {} disponible,
        // pero se requieren {} ({}% de {}).",
        // planItem.getName(), planItem.getId(), planItemAmount, amount,
        // supplyOrderPlanItem.getPercentage(),
        // orderTotal);
        // throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
        // }

        // if (!planItem.isDateInValidPeriod(deliveryDate)) {
        // log.warn("FECHA FUERA DE PERIODO: El item del plan '{}' (ID: {}) vence el {}
        // y la fecha de entrega es {}.",
        // planItem.getName(), planItem.getId(),
        // planItem.getEndDate() != null ? planItem.getEndDate().getTime() : "N/A",
        // deliveryDate != null ? deliveryDate.getTime() : "N/A");
        // throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
        // }
    }
}
