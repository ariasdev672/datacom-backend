package co.com.datacom.infrastructure.drivenAdapter.jpa.access;

import co.com.datacom.domain.models.access.gateway.UserAccessRepository;
import co.com.datacom.domain.models.access.gateway.UsernameRegistry;
import co.com.datacom.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UsernameRegistryAdapter implements UsernameRegistry {

    private final UserAccessRepository userAccessRepository;
    private final UsuarioRepository usuarioRepository;

    @Override
    public boolean exists(String username) {
        return existsExcluding(username, null);
    }

    @Override
    public boolean existsExcluding(String username, Long excludeUserAccessId) {
        if (username == null || username.isBlank()) {
            return false;
        }
        String normalized = username.trim().toLowerCase();
        var conflict = userAccessRepository.findByUsername(normalized);
        if (conflict.isPresent()) {
            if (excludeUserAccessId == null || !excludeUserAccessId.equals(conflict.get().getId())) {
                return true;
            }
        }
        return usuarioRepository.findByUsername(normalized).isPresent()
                || usuarioRepository.findByUsername(username.trim()).isPresent();
    }
}
