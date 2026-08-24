package co.com.datacom.dto.colaboradorasignacion;

import java.time.LocalDateTime;
import java.util.List;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AsignacionResponseDto {

    private String colaboradorId;
    private String colaboradorNombre;
    private List<AreaAsignadaDto> areas;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @Data
    @Builder
    public static class AreaAsignadaDto {
        private Long departamentoId;
        private String departamentoNombre;
    }
}
