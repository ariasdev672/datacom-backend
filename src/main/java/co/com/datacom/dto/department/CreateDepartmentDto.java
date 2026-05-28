package co.com.datacom.dto.department;

import co.com.datacom.domain.models.common.EstadoRegistro;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class CreateDepartmentDto {

    @NotBlank(message = "El nombre del departamento es requerido")
    @Size(min = 3, max = 100, message = "El nombre debe tener entre 3 y 100 caracteres")
    private String name;

    @Size(max = 20, message = "El código no puede superar los 20 caracteres")
    private String code;

    private String description;

    @NotNull(message = "El estado es requerido")
    private EstadoRegistro status;

    @Valid
    private List<AreaDto> areas = new ArrayList<>();
}
