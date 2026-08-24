package co.com.datacom.dto.colaboradorpermiso;

import java.time.LocalDateTime;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ColaboradorPermisoResponseDto {

    private Long id;
    private String colaboradorId;
    private String colaboradorNombre;
    private Long departamentoId;
    private String departamentoNombre;
    private boolean permisoCompras;
    private boolean permisoAprobaciones;
    private boolean permisoCreacionUsuarios;
    private boolean permisoEliminacionUsuarios;
    private boolean permisoEliminacionCompras;
    private boolean permisoEliminacionSolicitudes;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
