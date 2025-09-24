package co.com.datacom.infrastructure.drivenAdapter.jpa.supplier.mapper;

import co.com.datacom.domain.models.supplier.Supplier;
import co.com.datacom.infrastructure.drivenAdapter.jpa.supplier.data.SupplierData;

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
                .build();
    }
}
