package co.com.datacom.dto.colaboradorasignacion;

import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class AsignacionRequestDto {

    @NotBlank(message = "El identificador del colaborador es obligatorio")
    private String colaboradorId;

    @NotEmpty(message = "Debe seleccionar al menos un departamento")
    private List<Long> departamentoIds;
}
