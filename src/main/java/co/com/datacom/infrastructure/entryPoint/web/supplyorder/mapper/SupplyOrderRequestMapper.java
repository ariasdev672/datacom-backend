package co.com.datacom.infrastructure.entryPoint.web.supplyorder.mapper;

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
                .nivelAprobacion(request.getNivelAprobacion())
                .warranty(request.getWarranty())
                .ownerUserId(request.getOwnerUserId())
                .notes(request.getNotes())
                .shippingAddress(ShippingAddressDTOMapper.toEntity(request.getShippingAddress()))
                .details(request.getDetails() != null ? request.getDetails().stream().map(SupplyOrderDetailDTOMapper::toEntity).toList() : null)
                .approvers(request.getApprovers() != null ? request.getApprovers().stream().map(SupplyOrderApproverDTOMapper::toEntity).toList() : null)
                .projects(request.getProjects() != null ? request.getProjects().stream().map(SupplyOrderProjectDTOMapper::toEntity).toList() : null)
                .build();

    }
}
