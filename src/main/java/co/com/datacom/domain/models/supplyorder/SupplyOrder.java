package co.com.datacom.domain.models.supplyorder;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder(toBuilder = true)
public class SupplyOrder {
    private final String id;
    private final String subdireccion;
    private final String code;
    private final String description;
    private final String nivelAprobacion;
    private final String warranty;
    private final String ownerUserId;
    private final String notes;
    private final ShippingAddress shippingAddress;
    private final List<SupplyOrderDetail> details;
    private final List<SupplyOrderApprover> approvers;
    private final List<SupplyOrderProject> projects;
    public enum SupplyOrderState {
        ACTIVE,
        INACTIVE,
        REJECTED;

        public String getSupplyOrderStatus() {
            return switch (this) {
                case ACTIVE -> "Activo";
                case INACTIVE -> "Inactivo";
                case REJECTED -> "Rechazado";
            };
        }
    }

}
