package co.com.datacom.infrastructure.entryPoint.web.supplyorder.mapper;

import co.com.datacom.domain.models.supplyorder.ShippingAddress;
import co.com.datacom.infrastructure.entryPoint.web.supplyorder.dto.ShippingAddressDTO;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ShippingAddressDTOMapper {
    public static ShippingAddress toEntity(ShippingAddressDTO dto) {
        if (dto == null) {
            return null;
        }
        return ShippingAddress.builder()
                .contact(dto.getContact())
                .address(dto.getAddress())
                .deliveryDate(dto.getDeliveryDate())
                .cellphone(dto.getCellphone())
                .ciudad(dto.getCiudad())
                .departamento(dto.getDepartamento())
                .departamentoId(dto.getDepartamentoId())
                .departamentoNombre(dto.getDepartamentoNombre())
                .areaNombre(dto.getAreaNombre())
                .build();
    }

    public static ShippingAddressDTO toDTO(ShippingAddress shippingAddress) {
        if (shippingAddress == null) {
            return null;
        }
        return ShippingAddressDTO.builder()
                .contact(shippingAddress.getContact())
                .address(shippingAddress.getAddress())
                .deliveryDate(shippingAddress.getDeliveryDate())
                .cellphone(shippingAddress.getCellphone())
                .ciudad(shippingAddress.getCiudad())
                .departamento(shippingAddress.getDepartamento())
                .departamentoId(shippingAddress.getDepartamentoId())
                .departamentoNombre(shippingAddress.getDepartamentoNombre())
                .areaNombre(shippingAddress.getAreaNombre())
                .build();
    }
}
