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
public class SupplyOrderResponseDTO {
    private String id;
    private String code;
    private String subdireccion;
    private String description;
    private String approvalLevel; // ⭐ Código del enum
    private String approvalLevelDescription; // ⭐ Descripción del nivel
    private String notes;
    private String warranty;
    private String ownerUserId;
    private String status;
    private String statusDescription;
    private ShippingAddressDTO shippingAddress;
    private List<SupplyOrderDetailDTO> details;
    private List<SupplyOrderApproverDTO> approvers;
    private List<SupplyOrderPlanItemDTO> planItems;
    // Campos de abastecimiento
    private String procurementStatus;
    private String procurementAssigneeUserId;
    private SupplierInfoDTO supplier;
    private SatisfactionReceiptDTO satisfactionReceipt;
    private BigDecimal availableBudget;
}