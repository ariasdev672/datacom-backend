package co.com.datacom.domain.usecase.access;

import co.com.datacom.domain.models.access.gateway.UserAccessRepository;
import lombok.RequiredArgsConstructor;

/**
 * Verifica disponibilidad de username en tiempo real (con debounce desde el front).
 */
@RequiredArgsConstructor
public class CheckUsernameAvailabilityUseCase {

    private final UserAccessRepository userAccessRepository;

    public boolean execute(String username) {
        if (username == null || username.isBlank()) return false;
        return !userAccessRepository.existsByUsername(username.trim().toLowerCase());
    }
}
