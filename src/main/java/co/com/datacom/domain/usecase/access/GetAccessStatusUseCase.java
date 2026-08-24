package co.com.datacom.domain.usecase.access;

import co.com.datacom.domain.models.access.UserAccess;
import co.com.datacom.domain.models.access.gateway.UserAccessRepository;
import lombok.RequiredArgsConstructor;

import java.util.Optional;

/**
 * Devuelve si un colaborador ya tiene acceso y, de tenerlo, el ID asociado.
 * Útil para validar antes de iniciar el wizard.
 */
@RequiredArgsConstructor
public class GetAccessStatusUseCase {

    private final UserAccessRepository userAccessRepository;

    public Result execute(String collaboratorId) {
        Optional<UserAccess> existing = userAccessRepository.findByCollaboratorId(collaboratorId);
        if (existing.isEmpty()) {
            return new Result(false, null, null, null, null, null, null, null);
        }
        UserAccess access = existing.get();
        return new Result(
                true,
                access.getId(),
                access.getUsername(),
                access.getActive(),
                access.getForcePasswordChange(),
                access.getSendWelcomeEmail(),
                access.getRequireMfa(),
                access.getAccessToken()
        );
    }

    public record Result(
            boolean hasAccess,
            Long accessId,
            String username,
            Boolean active,
            Boolean forcePasswordChange,
            Boolean sendWelcomeEmail,
            Boolean requireMfa,
            String accessToken
    ) {}
}
