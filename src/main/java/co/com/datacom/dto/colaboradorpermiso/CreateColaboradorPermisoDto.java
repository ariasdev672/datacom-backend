package co.com.datacom.dto.colaboradorpermiso;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateColaboradorPermisoDto {

    @NotBlank(message = "El identificador del colaborador es obligatorio")
    private String colaboradorId;

    @NotNull(message = "El departamento es obligatorio")
    private Long departamentoId;

    private boolean permisoCompras;
    private boolean permisoAprobaciones;
    private boolean permisoCreacionUsuarios;
    private boolean permisoEliminacionUsuarios;
    private boolean permisoEliminacionCompras;
    private boolean permisoEliminacionSolicitudes;
}
