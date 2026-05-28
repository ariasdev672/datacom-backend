package co.com.datacom.infrastructure.entryPoint.web.supplier.dto;

import co.com.datacom.domain.models.supplier.AllyType;
import co.com.datacom.domain.models.supplier.Gender;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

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

    private AllyType allyType; // Tipo de aliado (proveedor, contratista)

    private LocalDate birthDate; // fecha nacimiento

    private Gender gender; // Sexo

    @Email
    private String institutionalEmail; // email Institucional

    private String municipalityCode; // Municipio ubicación (código)

    private String departmentCode; // Departamento (código)

    private Boolean localLabor; // Mano de obra local (Si/No)
}
