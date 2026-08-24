package co.com.datacom.dto.access;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Estado de acceso de un colaborador.
 * Sirve para validar en el frontend si un colaborador ya tiene acceso antes de crear uno nuevo.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AccessStatusDTO {
    private boolean hasAccess;
    private Long accessId;
    /** Username actual (solo cuando hasAccess es true). */
    private String username;
    private Boolean active;
    private Boolean forcePasswordChange;
    private Boolean sendWelcomeEmail;
    private Boolean requireMfa;
    private String accessToken;
}
