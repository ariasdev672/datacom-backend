package co.com.datacom.domain.models.supplyorder;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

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

    /**
     * Calcula el monto asignado basado en el porcentaje y el total de la orden
     */
    public static BigDecimal calculateAllocatedAmount(BigDecimal orderTotal, double percentage) {
        return orderTotal.multiply(BigDecimal.valueOf(percentage))
                .divide(BigDecimal.valueOf(100), 2, BigDecimal.ROUND_HALF_UP);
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
} 