package co.com.datacom.dto.colaboradorasignacion;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ColaboradorAsignadoDto {
    private String colaboradorId;
    private String nombreCompleto;
}
