package co.com.datacom.domain.models.supplyorder;

public enum SupplyOrderStatus {
    APPROVED("Aprobada"),
    REJECTED("Rechazada"),
    IN_PROGRESS("En progreso");

    private final String description;

    SupplyOrderStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
} 