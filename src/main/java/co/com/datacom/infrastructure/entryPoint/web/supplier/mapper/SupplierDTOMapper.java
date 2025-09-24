package co.com.datacom.infrastructure.entryPoint.web.supplier.mapper;

import co.com.datacom.domain.models.supplier.Supplier;
import co.com.datacom.infrastructure.entryPoint.web.supplier.dto.SupplierRequest;
import co.com.datacom.infrastructure.entryPoint.web.supplier.dto.SupplierResponse;

public class SupplierDTOMapper {
    private SupplierDTOMapper() {
    }

    public static Supplier toDomain(SupplierRequest request) {
        if (request == null)
            return null;
        return Supplier.builder()
                .id(request.getId())
                .nit(request.getNit())
                .name(request.getName())
                .address(request.getAddress())
                .phone(request.getPhone())
                .email(request.getEmail())
                .contactName(request.getContactName())
                .build();
    }

    public static SupplierResponse toResponse(Supplier supplier) {
        if (supplier == null)
            return null;
        return SupplierResponse.builder()
                .id(supplier.getId())
                .nit(supplier.getNit())
                .name(supplier.getName())
                .address(supplier.getAddress())
                .phone(supplier.getPhone())
                .email(supplier.getEmail())
                .contactName(supplier.getContactName())
                .build();
    }
}
