package co.com.datacom.domain.models.access.gateway;

/**
 * Verifica disponibilidad de username en todas las fuentes de credenciales del sistema.
 */
public interface UsernameRegistry {

    boolean exists(String username);

    /**
     * Verifica si el username está tomado, ignorando el registro de acceso indicado
     * (útil al actualizar credenciales sin cambiar el username).
     */
    boolean existsExcluding(String username, Long excludeUserAccessId);
}
