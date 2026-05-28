package co.com.datacom.domain.models.access.gateway;

import co.com.datacom.domain.models.access.UserAccess;

import java.util.Optional;

/**
 * Puerto (gateway) de persistencia para UserAccess.
 * La implementación vive en infrastructure/drivenAdapter/jpa/access.
 */
public interface UserAccessRepository {

    UserAccess save(UserAccess userAccess);

    Optional<UserAccess> findById(Long id);

    Optional<UserAccess> findByUsername(String username);

    Optional<UserAccess> findByCollaboratorId(String collaboratorId);

    boolean existsByUsername(String username);

    boolean existsByCollaboratorId(String collaboratorId);
}
