package co.com.datacom.permisson;

import java.util.List;
import java.util.UUID;

/**
 * PASO 2b — Otro puerto de entrada, complementario al de registrar.
 * Sirve para que el frontend pueda pedir "dame todos los permisos
 * del usuario X" (esto es lo que tu Pinia store llamaría al hacer
 * cargarPermisos()).
 */

public interface ConsultarPermisosUsuarioUseCase {
    List<PermisoRuta> consultarPorUsuario(UUID idUsuario);
}
