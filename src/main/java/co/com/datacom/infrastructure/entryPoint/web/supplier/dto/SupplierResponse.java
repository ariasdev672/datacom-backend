package co.com.datacom.infrastructure.entryPoint.web.supplier.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder(toBuilder = true)
@AllArgsConstructor
@NoArgsConstructor
public class SupplierResponse {
    private String id;
    private String nit;
    private String name;
    private String address;
    private String phone;
    private String email;
    private String contactName;
}
