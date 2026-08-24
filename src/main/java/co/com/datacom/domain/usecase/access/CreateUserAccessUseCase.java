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
 * Caso de uso central: crea el acceso de un colaborador al sistema.
 *
 * Reglas de negocio aplicadas:
 *  1. El colaborador debe existir.
 *  2. El colaborador NO puede tener un acceso previo (uno-a-uno).
 *  3. El username debe ser único.
 *  4. La password se hashea con BCrypt antes de persistir.
 *  5. Si se solicita envío de correo de bienvenida, se delega al gateway de email
 *     (en esta entrega se loguea — se debe inyectar EmailGateway para producción).
 *  6. El estado inicial respeta la opción forcePasswordChange.
 */
@RequiredArgsConstructor
public class CreateUserAccessUseCase {

    private static final Logger log = LoggerFactory.getLogger(CreateUserAccessUseCase.class);

    private final UserAccessRepository userAccessRepository;
    private final UsernameRegistry usernameRegistry;
    private final ColaboradorRepository colaboradorRepository;
    private final PasswordEncoder passwordEncoder;
    private final GenerateAccessTokenUseCase generateAccessTokenUseCase;

    public Result execute(Input input) {
        // 1) Verificar colaborador
        Colaborador colaborador = colaboradorRepository.findAll().stream()
                .filter(c -> input.collaboratorId().equals(c.getId()))
                .findFirst()
                .orElseThrow(() -> new BusinessException(409, "El colaborador no existe"));

        // 2) Verificar acceso previo
        if (userAccessRepository.existsByCollaboratorId(input.collaboratorId())) {
            throw new BusinessException(409, "Este colaborador ya tiene acceso al sistema");
        }

        // 3) Verificar username único
        String normalizedUsername = input.username().trim().toLowerCase();
        if (usernameRegistry.exists(normalizedUsername)) {
            throw new BusinessException(409, "El username ya está en uso");
        }

        // 4) Hashear password — NUNCA persistir texto plano
        String hash = passwordEncoder.encode(input.password());

        // 5) Decidir estado inicial
        AccessStatus status;
        if (Boolean.FALSE.equals(input.active())) {
            status = AccessStatus.BLOCKED;
        } else if (Boolean.TRUE.equals(input.forcePasswordChange())) {
            status = AccessStatus.PENDING_CHANGE;
        } else {
            status = AccessStatus.ACTIVE;
        }

        // 6) Si no llegó token desde el cliente, generamos uno
        String token = input.accessToken();
        if (token == null || token.isBlank()) {
            token = generateAccessTokenUseCase.execute();
        }

        UserAccess toSave = UserAccess.builder()
                .collaboratorId(colaborador.getId())
                .username(normalizedUsername)
                .passwordHash(hash)
                .accessToken(token)
                .active(input.active())
                .forcePasswordChange(input.forcePasswordChange())
                .sendWelcomeEmail(input.sendWelcomeEmail())
                .requireMfa(input.requireMfa())
                .accessStatus(status)
                .createdAt(LocalDateTime.now())
                .createdBy(input.createdBy())
                .tokenGeneratedAt(LocalDateTime.now())
                .build();

        UserAccess saved = userAccessRepository.save(toSave);
        log.info("Acceso creado para colaborador {} (username={}, status={})",
                colaborador.getId(), normalizedUsername, status);

        // 7) Envío de correo (stub: solo logueamos; inyectar EmailGateway real)
        boolean emailSent = false;
        if (Boolean.TRUE.equals(input.sendWelcomeEmail())) {
            log.info("[stub] Enviando correo de bienvenida a {}", colaborador.getCorreoElectronico());
            emailSent = true; // En producción: emailGateway.sendWelcome(colaborador, normalizedUsername)
        }

        return new Result(saved, colaborador.getNombreCompleto(), emailSent);
    }

    /** Parámetros de entrada del caso de uso (record por inmutabilidad). */
    public record Input(
            String collaboratorId,
            String username,
            String password,
            String accessToken,
            Boolean active,
            Boolean forcePasswordChange,
            Boolean sendWelcomeEmail,
            Boolean requireMfa,
            String createdBy
    ) {}

    public record Result(UserAccess access, String collaboratorName, boolean emailSent) {}

    /**
     * Excepción de negocio con código HTTP semántico.
     * El controller la traduce a la respuesta apropiada (409, 400, etc).
     */
    public static class BusinessException extends RuntimeException {
        private final int status;
        public BusinessException(int status, String message) {
            super(message);
            this.status = status;
        }
        public int getStatus() { return status; }
    }
}
