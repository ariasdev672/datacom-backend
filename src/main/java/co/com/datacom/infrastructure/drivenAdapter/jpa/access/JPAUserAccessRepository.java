package co.com.datacom.infrastructure.drivenAdapter.jpa.access;

import co.com.datacom.infrastructure.drivenAdapter.jpa.access.data.UserAccessData;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface JPAUserAccessRepository extends JpaRepository<UserAccessData, Long> {

    Optional<UserAccessData> findByUsername(String username);

    Optional<UserAccessData> findByCollaboratorId(String collaboratorId);

    boolean existsByUsername(String username);

    boolean existsByCollaboratorId(String collaboratorId);

    /**
     * Devuelve los IDs de colaboradores que ya tienen acceso creado.
     * Sirve para filtrar la búsqueda de colaboradores "sin acceso" en el Paso 1.
     */
    @org.springframework.data.jpa.repository.Query(
            "select ua.collaboratorId from UserAccessData ua"
    )
    List<String> findAllCollaboratorIdsWithAccess();
}
