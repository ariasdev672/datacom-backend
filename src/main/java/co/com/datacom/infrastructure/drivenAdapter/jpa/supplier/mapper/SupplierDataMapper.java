package co.com.datacom.infrastructure.drivenAdapter.jpa.supplier.mapper;

import co.com.datacom.domain.models.supplier.Supplier;
import co.com.datacom.infrastructure.drivenAdapter.jpa.supplier.data.SupplierData;
import co.com.datacom.domain.models.supplier.AllyType;
import co.com.datacom.domain.models.supplier.Gender;

public class SupplierDataMapper {
    private SupplierDataMapper() {
    }

    public static SupplierData toData(Supplier supplier) {
        if (supplier == null)
            return null;
        return SupplierData.builder()
                .id(supplier.getId())
                .active(true)
                .nit(supplier.getNit())
                .name(supplier.getName())
                .address(supplier.getAddress())
                .phone(supplier.getPhone())
                .email(supplier.getEmail())
                .contactName(supplier.getContactName())
                .allyType(supplier.getAllyType() != null ? supplier.getAllyType().name() : null)
                .birthDate(supplier.getBirthDate())
                .gender(supplier.getGender() != null ? supplier.getGender().name() : null)
                .institutionalEmail(supplier.getInstitutionalEmail())
                .municipalityCode(supplier.getMunicipalityCode())
                .departmentCode(supplier.getDepartmentCode())
                .localLabor(supplier.getLocalLabor())
                .build();
    }

    public static Supplier toDomain(SupplierData data) {
        if (data == null)
            return null;
        return Supplier.builder()
                .id(data.getId())
                .nit(data.getNit())
                .name(data.getName())
                .address(data.getAddress())
                .phone(data.getPhone())
                .email(data.getEmail())
                .contactName(data.getContactName())
                .allyType(data.getAllyType() != null ? AllyType.valueOf(data.getAllyType()) : null)
                .birthDate(data.getBirthDate())
                .gender(data.getGender() != null ? Gender.valueOf(data.getGender()) : null)
                .institutionalEmail(data.getInstitutionalEmail())
                .municipalityCode(data.getMunicipalityCode())
                .departmentCode(data.getDepartmentCode())
                .localLabor(data.getLocalLabor())
                .build();
    }
}
