package co.com.datacom.domain.models.supplyorder;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Relación entre una orden de suministro y un item de plan de abastecimiento
 * Reemplaza la funcionalidad de SupplyOrderProject
 */
@Data
@Builder(toBuilder = true)
public class SupplyOrderPlanItem {
    private final String id;
    private final String supplyOrderId;
    private final String planItemId;
    private final double percentage;
    private final BigDecimal allocatedAmount;
    private final String planItemDescription;

    /**
     * Calcula el monto asignado basado en el porcentaje y el total de la orden
     */
    public static BigDecimal calculateAllocatedAmount(BigDecimal orderTotal, double percentage) {
        return orderTotal.multiply(BigDecimal.valueOf(percentage))
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
    }

    /**
     * Verifica si el porcentaje es válido (entre 0 y 100)
     */
    public boolean isValidPercentage() {
        return percentage >= 0.0 && percentage <= 100.0;
    }

    /**
     * Verifica si el monto asignado es válido (mayor a 0)
     */
    public boolean isValidAmount() {
        return allocatedAmount != null && allocatedAmount.compareTo(BigDecimal.ZERO) > 0;
    }

    /**
     * Genera la descripción concatenada del plan y item separados por guión bajo
     * 
     * @param planName Nombre del plan de abastecimiento
     * @param itemName Nombre del item del plan
     * @return Descripción concatenada en formato "planName_itemName"
     */
    public static String generateDescription(String planName, String itemName) {
        if (planName == null || itemName == null) {
            return null;
        }
        return planName.trim() + "_" + itemName.trim();
    }

    /**
     * Verifica si la descripción del plan item es válida (no nula y no vacía)
     */
    public boolean hasValidDescription() {
        return planItemDescription != null && !planItemDescription.trim().isEmpty();
    }
}