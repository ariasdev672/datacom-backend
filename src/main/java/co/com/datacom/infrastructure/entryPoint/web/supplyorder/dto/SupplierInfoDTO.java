package co.com.datacom.infrastructure.entryPoint.web.supplyorder.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SupplierInfoDTO {
    private String supplierId;
    private String name;
    private String nit;
    private String contactName;
    private String email;
    private String phone;
    private String address;
}
