package co.com.datacom.infrastructure.entryPoint.web.supplyorder.mapper;

import co.com.datacom.domain.models.supplyorder.ApprovalLevel;
import co.com.datacom.domain.models.supplyorder.SupplyOrder;
import co.com.datacom.infrastructure.entryPoint.web.supplyorder.dto.SupplyOrderRequest;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class SupplyOrderRequestMapper {
    public static SupplyOrder toEntity(SupplyOrderRequest request){
        if(request == null){
            return null;
        }
        return SupplyOrder.builder()
                .id(request.getId())
                .subdireccion(request.getSubdireccion())
                .description(request.getDescription())
                .availableBudget(request.getAvailableBudget())
                .approvalLevel(parseApprovalLevel(request.getApprovalLevel())) // ⭐ Convertir String a enum
                .warranty(request.getWarranty())
                .ownerUserId(request.getOwnerUserId())
                .notes(request.getNotes())
                .requiereFlete(request.getRequiereFlete())
                .shippingAddress(ShippingAddressDTOMapper.toEntity(request.getShippingAddress()))
                .details(request.getDetails() != null ? request.getDetails().stream().map(SupplyOrderDetailDTOMapper::toEntity).toList() : null)
                .approvers(request.getApprovers() != null ? request.getApprovers().stream().map(SupplyOrderApproverDTOMapper::toEntity).toList() : null)
                .planItems(request.getPlanItems() != null ? request.getPlanItems().stream().map(SupplyOrderPlanItemDTOMapper::toEntity).toList() : null)
                .build();

    }
    
    /**
     * Convierte String a ApprovalLevel enum
     */
    private static ApprovalLevel parseApprovalLevel(String approvalLevelString) {
        if (approvalLevelString == null || approvalLevelString.trim().isEmpty()) {
            return null;
        }
        try {
            return ApprovalLevel.valueOf(approvalLevelString.trim());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Nivel de aprobación inválido: " + approvalLevelString);
        }
    }
}
