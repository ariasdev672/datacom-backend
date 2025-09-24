package co.com.datacom.infrastructure.entryPoint.web.supplier.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder(toBuilder = true)
@AllArgsConstructor
@NoArgsConstructor
public class SupplierRequest {
    private String id; // optional on create

    @NotBlank
    private String nit;

    @NotBlank
    private String name;

    private String address;
    private String phone;

    @Email
    private String email;

    private String contactName;
}
