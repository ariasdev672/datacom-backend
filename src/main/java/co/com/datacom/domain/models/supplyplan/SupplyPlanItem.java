package co.com.datacom.domain.models.supplyplan;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Calendar;

/**
 * Item de un plan de abastecimiento que representa una categoría o línea presupuestal
 */
@Data
@Builder(toBuilder = true)
public class SupplyPlanItem {
    private final String id;
    private final String planId;
    private final String name;
    private final String description;
    private final BigDecimal totalBudget;
    private final BigDecimal usedBudget;
    private final Calendar startDate;
    private final Calendar endDate;
    private final boolean active;

    /**
     * Calcula el presupuesto disponible al restar del total el usado y el reservado
     */
    public BigDecimal getAvailableBudget() {
        return totalBudget.subtract(usedBudget);
    }

    /**
     * Verifica si puede asignar el monto especificado
     */
    public boolean canAllocateAmount(BigDecimal amount) {
        if (!active) {
            return false;
        }
        return getAvailableBudget().compareTo(amount) >= 0;
    }
    /**
     * Verifica si la fecha está dentro del período válido (usando Calendar)
     */
    public boolean isDateInValidPeriod(Calendar date) {
        if (!active || startDate == null || endDate == null) {
            return false;
        }
        
        return !date.before(startDate) && !date.after(endDate);
    }

    /**
     * Verifica si el item está activo
     */
    public boolean isActive() {
        return active;
    }

    /**
     * Incrementa el presupuesto usado
     */
    public SupplyPlanItem incrementUsedBudget(BigDecimal amount) {
        return this.toBuilder()
                .usedBudget(usedBudget.add(amount))
                .build();
    }

    /**
     * Decrementa el presupuesto usado
     */
    public SupplyPlanItem decrementUsedBudget(BigDecimal amount) {
        BigDecimal newUsedBudget = usedBudget.subtract(amount);
        if (newUsedBudget.compareTo(BigDecimal.ZERO) < 0) {
            newUsedBudget = BigDecimal.ZERO;
        }
        return this.toBuilder()
                .usedBudget(newUsedBudget)
                .build();
    }
} 