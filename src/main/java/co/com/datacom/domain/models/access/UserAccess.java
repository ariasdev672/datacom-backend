package co.com.datacom.domain.models.access;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Acceso de un colaborador al sistema (POJO de dominio, sin JPA).
 *
 * Reglas clave:
 * - Un colaborador tiene como máximo UN acceso (collaboratorId único).
 * - La password se guarda hasheada con BCrypt — nunca en texto plano.
 * - El accessToken se genera en el servidor con UUID + formato XXXX-XXXX-XXXX-XXXX.
 */
@Data
@Builder(toBuilder = true)
@AllArgsConstructor
@NoArgsConstructor
public class UserAccess {

    private Long id;
    private String collaboratorId;          // FK → colaboradores.id (String UUID en el modelo real)
    private String username;
    private String passwordHash;            // BCrypt hash (no se expone al cliente)
    private String accessToken;             // Formato: XXXX-XXXX-XXXX-XXXX

    private Boolean active;
    private Boolean forcePasswordChange;
    private Boolean sendWelcomeEmail;
    private Boolean requireMfa;

    private AccessStatus accessStatus;

    private LocalDateTime createdAt;
    private String createdBy;
    private LocalDateTime lastLogin;
    private LocalDateTime tokenGeneratedAt;
}
