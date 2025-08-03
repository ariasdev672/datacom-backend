package co.com.datacom.domain.models.supplyplan;

/**
 * Estados posibles de un plan de abastecimiento
 */
public enum SupplyPlanStatus {
    DRAFT("Borrador"),
    ACTIVE("Activo"),
    INACTIVE("Inactivo"),
    COMPLETED("Completado"),
    CANCELLED("Cancelado");

    private final String description;

    SupplyPlanStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public boolean isActive() {
        return this == ACTIVE;
    }

    public boolean canBeModified() {
        return this == DRAFT || this == ACTIVE;
    }
} 