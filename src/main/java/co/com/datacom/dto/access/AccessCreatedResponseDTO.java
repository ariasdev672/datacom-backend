package co.com.datacom.dto.access;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Respuesta de éxito al crear un acceso.
 * IMPORTANTE: NUNCA expone passwordHash ni password en texto plano.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AccessCreatedResponseDTO {
    private Long id;
    private String collaboratorId;
    private String collaboratorName;
    private String username;
    private String accessStatus;
    private Boolean forcePasswordChange;
    private Boolean emailSent;
    private LocalDateTime createdAt;
}
