package co.com.datacom.permisson;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

/**
 * PASO 4b — Igual que el anterior, pero para la consulta.
 */


@Service
public class ConsultarPermisosUsuarioService implements ConsultarPermisosUsuarioUseCase {

    private final PermisoRutaRepositoryPort permisoRutaRepositoryPort;

    public ConsultarPermisosUsuarioService(PermisoRutaRepositoryPort permisoRutaRepositoryPort) {
        this.permisoRutaRepositoryPort = permisoRutaRepositoryPort;
    }

    @Override
    public List<PermisoRuta> consultarPorUsuario(UUID idUsuario) {
        return permisoRutaRepositoryPort.findByUsuario(UUID.fromString(idUsuario.toString()));
    }
}
