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
        return new Result(existing.isPresent(), existing.map(UserAccess::getId).orElse(null));
    }

    public record Result(boolean hasAccess, Long accessId) {}
}
