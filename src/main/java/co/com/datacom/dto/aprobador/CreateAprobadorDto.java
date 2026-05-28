package co.com.datacom.dto.aprobador;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreateAprobadorDto {

    @NotBlank(message = "El identificador del colaborador es obligatorio")
    private String collaboratorId;

    private boolean puedeCrear;
    private boolean puedeActualizar;
    private boolean puedeEliminar;
}
