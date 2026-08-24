package co.com.datacom.dto.colaboradorpermiso;

import java.util.List;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SesionColaboradorPermisoResponseDto {

    private String username;
    private String colaboradorId;
    private String colaboradorNombre;
    private List<ColaboradorPermisoResponseDto> asignaciones;
}
