package co.com.datacom.domain.usecase.access;

import co.com.datacom.domain.models.access.gateway.UsernameRegistry;
import lombok.RequiredArgsConstructor;

/**
 * Verifica disponibilidad de username en tiempo real (con debounce desde el front).
 */
@RequiredArgsConstructor
public class CheckUsernameAvailabilityUseCase {

    private final UsernameRegistry usernameRegistry;

    public boolean execute(String username) {
        return execute(username, null);
    }

    public boolean execute(String username, Long excludeUserAccessId) {
        if (username == null || username.isBlank()) return false;
        return !usernameRegistry.existsExcluding(username.trim().toLowerCase(), excludeUserAccessId);
    }
}
