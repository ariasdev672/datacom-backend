package co.com.datacom.infrastructure.entryPoint.web.supplyorder.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@Builder(toBuilder = true)
@AllArgsConstructor
@NoArgsConstructor
public class SupplyOrderRequest {
    private String id;
    private String subdireccion;
    private String description;
    private BigDecimal availableBudget;
    private String approvalLevel;  // ⭐ CAMBIO: String que será convertido a enum
    private String notes;
    private String warranty;
    private String ownerUserId;
    private Boolean requiereFlete;
    private ShippingAddressDTO shippingAddress;
    private List<SupplyOrderDetailDTO> details;
    private List<SupplyOrderApproverDTO> approvers;
    private List<SupplyOrderPlanItemDTO> planItems;

}
