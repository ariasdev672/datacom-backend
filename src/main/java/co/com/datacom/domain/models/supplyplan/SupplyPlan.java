package co.com.datacom.domain.models.supplyplan;

import lombok.Builder;
import lombok.Data;
import org.jetbrains.annotations.NotNull;

import java.math.BigDecimal;
import java.util.Calendar;
import java.util.List;

/**
 * Plan de abastecimiento que contiene múltiples items presupuestales
 */
@Data
@Builder(toBuilder = true)
public class SupplyPlan {
    private final String id;
    private final String name;
    private final String description;
    private final String ownerId;
    private final int year;
    private final SupplyPlanStatus status;
    private final Calendar startDate;
    private final Calendar endDate;
    private final List<SupplyPlanItem> items;
    private final Calendar createdAt;
    private final Calendar updatedAt;

    /**
     * Calcula el presupuesto total del plan (solo items activos)
     */
    public BigDecimal getTotalBudget() {
        if (items == null || items.isEmpty()) {
            return BigDecimal.ZERO;
        }
        return items.stream()
                .filter(SupplyPlanItem::isActive)
                .map(SupplyPlanItem::getTotalBudget)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    /**
     * Calcula el presupuesto usado del plan (solo items activos)
     */
    public BigDecimal getUsedBudget() {
        if (items == null || items.isEmpty()) {
            return BigDecimal.ZERO;
        }
        return items.stream()
                .filter(SupplyPlanItem::isActive)
                .map(SupplyPlanItem::getUsedBudget)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    /**
     * Calcula el presupuesto disponible del plan
     */
    public BigDecimal getAvailableBudget() {
        return getTotalBudget().subtract(getUsedBudget());
    }

    /**
     * Calcula el porcentaje de utilización del plan
     */
    public BigDecimal getUtilizationPercentage() {
        BigDecimal totalBudget = getTotalBudget();
        if (totalBudget.compareTo(BigDecimal.ZERO) == 0) {
            return BigDecimal.ZERO;
        }
        return getUsedBudget().multiply(BigDecimal.valueOf(100))
                .divide(totalBudget, 2, BigDecimal.ROUND_HALF_UP);
    }

    /**
     * Verifica si el plan está activo
     */
    public boolean isActive() {
        return status != null && status.isActive();
    }

    /**
     * Verifica si el plan puede ser modificado
     */
    public boolean canBeModified() {
        return status != null && status.canBeModified();
    }

    /**
     * Verifica si el plan tiene aprobaciones u operaciones pendientes
     */
    public boolean hasPendingApprovals() {
        return status == SupplyPlanStatus.PENDING
                || status == SupplyPlanStatus.PENDING_AUTHORIZATION
                || status == SupplyPlanStatus.PENDING_SUPPLY;
    }

    /**
     * Busca un item por ID
     */
    public SupplyPlanItem findItemById(String itemId) {
        if (items == null || items.isEmpty()) {
            return null;
        }
        return items.stream()
                .filter(item -> item.getId().equals(itemId))
                .findFirst()
                .orElse(null);
    }

    /**
     * Busca items activos
     */
    public List<SupplyPlanItem> getActiveItems() {
        if (items == null) {
            return List.of();
        }
        return items.stream()
                .filter(SupplyPlanItem::isActive)
                .toList();
    }

    /**
     * Verifica si la fecha está dentro del período del plan
     */
    public boolean isDateInValidPeriod(Calendar date) {
        if (startDate == null || endDate == null) {
            return false;
        }
        return !date.before(startDate) && !date.after(endDate);
    }

    /**
     * Actualiza el estado del plan
     */
    public SupplyPlan updateStatus(SupplyPlanStatus newStatus) {
        return this.toBuilder()
                .status(newStatus)
                .updatedAt(Calendar.getInstance())
                .build();
    }

    /**
     * Agrega un item al plan
     */
    public SupplyPlan addItem(SupplyPlanItem item) {
        List<SupplyPlanItem> newItems = items != null ? 
            new java.util.ArrayList<>(items) : new java.util.ArrayList<>();
        newItems.add(item);
        
        return this.toBuilder()
                .items(newItems)
                .updatedAt(Calendar.getInstance())
                .build();
    }

    /**
     * Actualiza un item del plan
     */
    public SupplyPlan updateItem(SupplyPlanItem updatedItem) {
        if (items == null) {
            return this;
        }
        
        List<SupplyPlanItem> newItems = items.stream()
                .map(item -> item.getId().equals(updatedItem.getId()) ? updatedItem : item)
                .toList();
        
        return this.toBuilder()
                .items(newItems)
                .updatedAt(Calendar.getInstance())
                .build();
    }

    /**
     * Elimina un item del plan
     */
    public SupplyPlan removeItem(String itemId) {
        if (items == null) {
            return this;
        }
        
        List<SupplyPlanItem> newItems = items.stream()
                .filter(item -> !item.getId().equals(itemId))
                .toList();
        
        return this.toBuilder()
                .items(newItems)
                .updatedAt(Calendar.getInstance())
                .build();
    }
} 