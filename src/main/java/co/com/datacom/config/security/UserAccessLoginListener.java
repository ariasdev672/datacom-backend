package co.com.datacom.config.security;

import co.com.datacom.domain.models.access.UserAccess;
import co.com.datacom.domain.models.access.gateway.UserAccessRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.security.authentication.event.AuthenticationSuccessEvent;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class UserAccessLoginListener {

    private final UserAccessRepository userAccessRepository;

    @EventListener
    public void onAuthenticationSuccess(AuthenticationSuccessEvent event) {
        if (event.getAuthentication() == null) {
            return;
        }
        String username = event.getAuthentication().getName();
        if (username == null || username.isBlank()) {
            return;
        }
        userAccessRepository.findByUsername(username.trim().toLowerCase())
                .ifPresent(this::recordLogin);
    }

    private void recordLogin(UserAccess access) {
        access.setLastLogin(LocalDateTime.now());
        userAccessRepository.save(access);
    }
}
