package co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.mappers;

import co.com.datacom.domain.models.supplyorder.ShippingAddress;
import co.com.datacom.domain.models.supplyorder.SupplyOrder;
import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.data.SupplyOrderData;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.stream.Collectors;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class SupplyOrderDataMapper {

    public static SupplyOrderData toData(SupplyOrder supplyOrder){
        SupplyOrderData supplyOrderData = SupplyOrderData.builder()
                .id(supplyOrder.getId())
                .code(supplyOrder.getCode())
                .subdireccion(supplyOrder.getSubdireccion())
                .nivelAprobacion(supplyOrder.getNivelAprobacion())
                .description(supplyOrder.getDescription())
                .warranty(supplyOrder.getWarranty())
                .ownerUserId(supplyOrder.getOwnerUserId())
                .address(supplyOrder.getShippingAddress().getAddress())
                .contact(supplyOrder.getShippingAddress().getContact())
                .cellphone(supplyOrder.getShippingAddress().getCellphone())
                .deliveryDate(supplyOrder.getShippingAddress().getDeliveryDate())
                .notes(supplyOrder.getNotes())
                .build();

        if (supplyOrder.getDetails() != null) {
            supplyOrderData.setDetails(supplyOrder.getDetails().stream()
                    .map(SupplyOrderDetailDataMapper::toData)
                    .toList());
        }
        if (supplyOrder.getApprovers() != null) {
            supplyOrderData.setApprovers(supplyOrder.getApprovers().stream()
                    .map(SupplyOrderApproverDataMapper::toData)
                    .toList());
        }
        if(supplyOrder.getProjects() != null){
            supplyOrderData.setProjects(supplyOrder.getProjects().stream()
                    .map(SupplyOrderProjectDataMapper::toData)
                    .toList());
        }
        return supplyOrderData;
    }

    public static SupplyOrder toEntity(SupplyOrderData supplyOrderData){
        if(supplyOrderData == null){
            return null;
        }

        ShippingAddress shippingAddress = ShippingAddress.builder()
                .address(supplyOrderData.getAddress())
                .contact(supplyOrderData.getContact())
                .cellphone(supplyOrderData.getCellphone())
                .deliveryDate(supplyOrderData.getDeliveryDate())
                .build();

        return SupplyOrder.builder()
                .id(supplyOrderData.getId())
                .code(supplyOrderData.getCode())
                .subdireccion(supplyOrderData.getSubdireccion())
                .nivelAprobacion(supplyOrderData.getNivelAprobacion())
                .description(supplyOrderData.getDescription())
                .warranty(supplyOrderData.getWarranty())
                .ownerUserId(supplyOrderData.getOwnerUserId())
                .notes(supplyOrderData.getNotes())
                .shippingAddress(shippingAddress)
                .details(supplyOrderData.getDetails() != null ?
                        supplyOrderData.getDetails().stream()
                                .map(SupplyOrderDetailDataMapper::toEntity)
                                .collect(Collectors.toList()) : null)
                .approvers(supplyOrderData.getApprovers() != null ?
                        supplyOrderData.getApprovers().stream()
                                .map(SupplyOrderApproverDataMapper::toEntity)
                                .collect(Collectors.toList()) : null)
                .projects(supplyOrderData.getProjects() != null ?
                        supplyOrderData.getProjects().stream()
                                .map(SupplyOrderProjectDataMapper::toEntity)
                                .collect(Collectors.toList()) : null)
                .build();
    }
}
