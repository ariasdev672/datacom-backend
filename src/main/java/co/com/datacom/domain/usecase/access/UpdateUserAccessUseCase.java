package co.com.datacom.domain.usecase.access;

import co.com.datacom.domain.models.access.AccessStatus;
import co.com.datacom.domain.models.access.UserAccess;
import co.com.datacom.domain.models.access.gateway.UserAccessRepository;
import co.com.datacom.domain.models.access.gateway.UsernameRegistry;
import co.com.datacom.domain.models.talentohumano.Colaborador;
import co.com.datacom.domain.models.talentohumano.gateway.ColaboradorRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;

/**
 * Actualiza credenciales y opciones de seguridad de un acceso existente.
 * Caso típico: el colaborador olvidó su usuario/contraseña y un administrador las restablece.
 */
@RequiredArgsConstructor
public class UpdateUserAccessUseCase {

    private static final Logger log = LoggerFactory.getLogger(UpdateUserAccessUseCase.class);

    private final UserAccessRepository userAccessRepository;
    private final UsernameRegistry usernameRegistry;
    private final ColaboradorRepository colaboradorRepository;
    private final PasswordEncoder passwordEncoder;

    public Result execute(Input input) {
        UserAccess existing = userAccessRepository.findById(input.accessId())
                .orElseThrow(() -> new BusinessException(404, "El acceso no existe"));

        String normalizedUsername = input.username().trim().toLowerCase();
        if (usernameRegistry.existsExcluding(normalizedUsername, existing.getId())) {
            throw new BusinessException(409, "El username ya está en uso");
        }

        AccessStatus status;
        if (Boolean.FALSE.equals(input.active())) {
            status = AccessStatus.BLOCKED;
        } else if (Boolean.TRUE.equals(input.forcePasswordChange())) {
            status = AccessStatus.PENDING_CHANGE;
        } else {
            status = AccessStatus.ACTIVE;
        }

        String token = input.accessToken();
        if (token == null || token.isBlank()) {
            token = existing.getAccessToken();
        }

        UserAccess updated = existing.toBuilder()
                .username(normalizedUsername)
                .passwordHash(passwordEncoder.encode(input.password()))
                .accessToken(token)
                .active(input.active())
                .forcePasswordChange(input.forcePasswordChange())
                .sendWelcomeEmail(input.sendWelcomeEmail())
                .requireMfa(input.requireMfa())
                .accessStatus(status)
                .build();

        UserAccess saved = userAccessRepository.save(updated);
        log.info("Acceso actualizado para colaborador {} (username={}, status={})",
                saved.getCollaboratorId(), normalizedUsername, status);

        String collaboratorName = colaboradorRepository.findAll().stream()
                .filter(c -> saved.getCollaboratorId().equals(c.getId()))
                .findFirst()
                .map(Colaborador::getNombreCompleto)
                .orElse("Colaborador");

        boolean emailSent = false;
        if (Boolean.TRUE.equals(input.sendWelcomeEmail())) {
            log.info("[stub] Reenviando correo de bienvenida tras actualizar acceso de {}", saved.getCollaboratorId());
            emailSent = true;
        }

        return new Result(saved, collaboratorName, emailSent);
    }

    public record Input(
            Long accessId,
            String username,
            String password,
            String accessToken,
            Boolean active,
            Boolean forcePasswordChange,
            Boolean sendWelcomeEmail,
            Boolean requireMfa
    ) {}

    public record Result(UserAccess access, String collaboratorName, boolean emailSent) {}

    public static class BusinessException extends RuntimeException {
        private final int status;

        public BusinessException(int status, String message) {
            super(message);
            this.status = status;
        }

        public int getStatus() {
            return status;
        }
    }
}
