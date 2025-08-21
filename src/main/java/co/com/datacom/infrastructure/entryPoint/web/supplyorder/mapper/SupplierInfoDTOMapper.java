package co.com.datacom.infrastructure.entryPoint.web.supplyorder.mapper;

import co.com.datacom.domain.models.supplyorder.SupplierInfo;
import co.com.datacom.infrastructure.entryPoint.web.supplyorder.dto.SupplierInfoDTO;

public class SupplierInfoDTOMapper {
    private SupplierInfoDTOMapper() {
    }

    public static SupplierInfo toEntity(SupplierInfoDTO dto) {
        if (dto == null)
            return null;
        return SupplierInfo.builder()
                .supplierId(dto.getSupplierId())
                .name(dto.getName())
                .nit(dto.getNit())
                .contactName(dto.getContactName())
                .email(dto.getEmail())
                .phone(dto.getPhone())
                .address(dto.getAddress())
                .build();
    }

    public static SupplierInfoDTO toDTO(SupplierInfo supplier) {
        if (supplier == null)
            return null;
        return SupplierInfoDTO.builder()
                .supplierId(supplier.getSupplierId())
                .name(supplier.getName())
                .nit(supplier.getNit())
                .contactName(supplier.getContactName())
                .email(supplier.getEmail())
                .phone(supplier.getPhone())
                .address(supplier.getAddress())
                .build();
    }
}
