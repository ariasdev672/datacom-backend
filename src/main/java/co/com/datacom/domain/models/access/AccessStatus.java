package co.com.datacom.domain.models.access;

/**
 * Estados posibles para un acceso de usuario al sistema.
 *
 * - ACTIVE: el colaborador puede ingresar normalmente.
 * - BLOCKED: el acceso está suspendido (por seguridad o decisión administrativa).
 * - PENDING_CHANGE: el colaborador debe cambiar contraseña antes de operar.
 */
public enum AccessStatus {
    ACTIVE,
    BLOCKED,
    PENDING_CHANGE
}
