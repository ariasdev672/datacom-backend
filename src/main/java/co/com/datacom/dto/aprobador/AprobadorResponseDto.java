package co.com.datacom.dto.aprobador;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AprobadorResponseDto {

    private Long id;
    private String collaboratorId;
    private boolean puedeCrear;
    private boolean puedeActualizar;
    private boolean puedeEliminar;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
