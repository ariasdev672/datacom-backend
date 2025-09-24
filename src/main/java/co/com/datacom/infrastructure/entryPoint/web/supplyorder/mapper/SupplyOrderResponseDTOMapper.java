package co.com.datacom.infrastructure.entryPoint.web.supplyorder.mapper;

import co.com.datacom.domain.models.supplyorder.SupplyOrder;
import co.com.datacom.domain.models.supplyorder.SupplyOrderStatus;
import co.com.datacom.domain.models.supplyorder.SupplyOrderStatusCalculator;
import co.com.datacom.infrastructure.entryPoint.web.supplyorder.dto.SupplyOrderResponseDTO;

import java.util.List;
import java.util.stream.Collectors;

public class SupplyOrderResponseDTOMapper {

    private SupplyOrderResponseDTOMapper() {
        // Private constructor for utility class
    }

    public static SupplyOrderResponseDTO toDTO(SupplyOrder supplyOrder) {
        if (supplyOrder == null) {
            return null;
        }

        // Calcular el estado de la solicitud
        // SupplyOrderStatus status =
        // SupplyOrderStatusCalculator.calculateStatus(supplyOrder.getApprovers());

        return SupplyOrderResponseDTO.builder()
                .id(supplyOrder.getId())
                .code(supplyOrder.getCode())
                .subdireccion(supplyOrder.getSubdireccion())
                .availableBudget(supplyOrder.getAvailableBudget())
                .description(supplyOrder.getDescription())
                .approvalLevel(supplyOrder.getApprovalLevel() != null ? supplyOrder.getApprovalLevel().name() : null)
                .approvalLevelDescription(supplyOrder.getApprovalLevelDescription()) // ⭐ Descripción del nivel
                .notes(supplyOrder.getNotes())
                .warranty(supplyOrder.getWarranty())
                .ownerUserId(supplyOrder.getOwnerUserId())
                // .status(status.name())
                // .statusDescription(status.getDescription())
                .status(supplyOrder.getState().name())
                .statusDescription(supplyOrder.getState().getSupplyOrderStatus())
                .procurementAssigneeUserId(supplyOrder.getAssignment().getUserId())
                .shippingAddress(ShippingAddressDTOMapper.toDTO(supplyOrder.getShippingAddress()))
                .details(SupplyOrderDetailDTOMapper.toDTOList(supplyOrder.getDetails()))
                .approvers(SupplyOrderApproverDTOMapper.toDTOList(supplyOrder.getApprovers()))
                .planItems(SupplyOrderPlanItemDTOMapper.toDTOList(supplyOrder.getPlanItems()))
                .build();
    }

    public static List<SupplyOrderResponseDTO> toDTOList(List<SupplyOrder> supplyOrders) {
        if (supplyOrders == null) {
            return null;
        }
        return supplyOrders.stream()
                .map(SupplyOrderResponseDTOMapper::toDTO)
                .collect(Collectors.toList());
    }
}