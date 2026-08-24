package co.com.datacom.dto.colaboradorpermiso;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateSesionColaboradorPermisoDto {

    @NotNull(message = "El departamento es obligatorio")
    private Long departamentoId;

    private boolean permisoCompras;
    private boolean permisoAprobaciones;
    private boolean permisoCreacionUsuarios;
    private boolean permisoEliminacionUsuarios;
    private boolean permisoEliminacionCompras;
    private boolean permisoEliminacionSolicitudes;
}
