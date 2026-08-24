package co.com.datacom.permisson;

import org.springframework.stereotype.Service;

/**
 * PASO 4 — La capa de APLICACIÓN.
 * -----------------------------------------------------------------
 * Aquí se implementa el "qué hacer" del paso 2. Esta clase es la que
 * de verdad ejecuta la lógica: recibe el permiso y le pide al puerto
 * de salida (paso 3) que lo guarde.
 *
 * Fíjate que esta clase NO sabe qué hay detrás de
 * `PermisoRutaRepositoryPort` (no sabe que es Hibernate) — solo conoce
 * la interfaz. Eso es lo que permite cambiar de tecnología sin romper
 * esta clase.
 *
 * @Service es la única anotación de Spring aquí, y solo sirve para que
 * Spring la registre como un bean inyectable.
 */


@Service
public class RegistrarPermisoRutaService implements RegistrarPermisoRutaUseCase{
    private final PermisoRutaRepositoryPort permisoRutaRepositoryPort;

    public RegistrarPermisoRutaService(PermisoRutaRepositoryPort permisoRutaRepositoryPort) {
        this.permisoRutaRepositoryPort = permisoRutaRepositoryPort;
    }

    @Override
    public void register(PermisoRuta permisoRuta) {
        permisoRutaRepositoryPort.save(permisoRuta);
    }
}
