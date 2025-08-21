package co.com.datacom.domain.models.supplyorder;

import lombok.Builder;
import lombok.Data;

@Data
@Builder(toBuilder = true)
public class SupplierInfo {
    private final String supplierId; // opcional si existe módulo de proveedores
    private final String name;
    private final String nit;
    private final String contactName;
    private final String email;
    private final String phone;
    private final String address;
}
