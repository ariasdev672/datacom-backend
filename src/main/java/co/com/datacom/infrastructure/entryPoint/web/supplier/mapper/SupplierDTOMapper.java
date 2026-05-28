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
                .allyType(request.getAllyType())
                .birthDate(request.getBirthDate())
                .gender(request.getGender())
                .institutionalEmail(request.getInstitutionalEmail())
                .municipalityCode(request.getMunicipalityCode())
                .departmentCode(request.getDepartmentCode())
                .localLabor(request.getLocalLabor())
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
                .allyType(supplier.getAllyType())
                .birthDate(supplier.getBirthDate())
                .gender(supplier.getGender())
                .institutionalEmail(supplier.getInstitutionalEmail())
                .municipalityCode(supplier.getMunicipalityCode())
                .departmentCode(supplier.getDepartmentCode())
                .localLabor(supplier.getLocalLabor())
                .build();
    }
}
