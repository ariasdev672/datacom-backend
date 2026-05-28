package co.com.datacom.infrastructure.entryPoint.web.supplier.dto;

import co.com.datacom.domain.models.supplier.AllyType;
import co.com.datacom.domain.models.supplier.Gender;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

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
    private AllyType allyType;
    private LocalDate birthDate;
    private Gender gender;
    private String institutionalEmail;
    private String municipalityCode;
    private String departmentCode;
    private Boolean localLabor;
}
