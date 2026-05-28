package co.com.datacom.infrastructure.drivenAdapter.jpa.access;

import co.com.datacom.domain.models.access.UserAccess;
import co.com.datacom.domain.models.access.gateway.UserAccessRepository;
import co.com.datacom.infrastructure.drivenAdapter.jpa.access.data.UserAccessData;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Adapter JPA que materializa el gateway de dominio.
 * Mapea bidireccionalmente UserAccess (dominio) ↔ UserAccessData (JPA).
 */
@Repository
@RequiredArgsConstructor
public class UserAccessRepositoryAdapter implements UserAccessRepository {

    private final JPAUserAccessRepository repository;

    @Override
    public UserAccess save(UserAccess userAccess) {
        UserAccessData saved = repository.save(toData(userAccess));
        return toDomain(saved);
    }

    @Override
    public Optional<UserAccess> findById(Long id) {
        return repository.findById(id).map(this::toDomain);
    }

    @Override
    public Optional<UserAccess> findByUsername(String username) {
        return repository.findByUsername(username).map(this::toDomain);
    }

    @Override
    public Optional<UserAccess> findByCollaboratorId(String collaboratorId) {
        return repository.findByCollaboratorId(collaboratorId).map(this::toDomain);
    }

    @Override
    public boolean existsByUsername(String username) {
        return repository.existsByUsername(username);
    }

    @Override
    public boolean existsByCollaboratorId(String collaboratorId) {
        return repository.existsByCollaboratorId(collaboratorId);
    }

    // ---------------- Mappers ----------------

    private UserAccessData toData(UserAccess d) {
        return UserAccessData.builder()
                .id(d.getId())
                .collaboratorId(d.getCollaboratorId())
                .username(d.getUsername())
                .passwordHash(d.getPasswordHash())
                .accessToken(d.getAccessToken())
                .active(d.getActive())
                .forcePasswordChange(d.getForcePasswordChange())
                .sendWelcomeEmail(d.getSendWelcomeEmail())
                .requireMfa(d.getRequireMfa())
                .accessStatus(d.getAccessStatus())
                .createdAt(d.getCreatedAt())
                .createdBy(d.getCreatedBy())
                .lastLogin(d.getLastLogin())
                .tokenGeneratedAt(d.getTokenGeneratedAt())
                .build();
    }

    private UserAccess toDomain(UserAccessData e) {
        return UserAccess.builder()
                .id(e.getId())
                .collaboratorId(e.getCollaboratorId())
                .username(e.getUsername())
                .passwordHash(e.getPasswordHash())
                .accessToken(e.getAccessToken())
                .active(e.getActive())
                .forcePasswordChange(e.getForcePasswordChange())
                .sendWelcomeEmail(e.getSendWelcomeEmail())
                .requireMfa(e.getRequireMfa())
                .accessStatus(e.getAccessStatus())
                .createdAt(e.getCreatedAt())
                .createdBy(e.getCreatedBy())
                .lastLogin(e.getLastLogin())
                .tokenGeneratedAt(e.getTokenGeneratedAt())
                .build();
    }
}
