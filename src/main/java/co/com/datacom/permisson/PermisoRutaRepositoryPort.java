package co.com.datacom.permisson;

import java.util.List;
import java.util.UUID;

/**
 * PASO 3 — Puerto de SALIDA ("out").
 * -----------------------------------------------------------------
 * El dominio necesita "guardar" y "buscar" permisos, pero no le
 * importa si eso se hace con Hibernate, MongoDB o un archivo de texto.
 * Por eso define esta interfaz, y quien la implemente (el adaptador
 * de persistencia, paso 5) decide la tecnología.
 */

public interface PermisoRutaRepositoryPort {
    void save(PermisoRuta permisoRuta);
    List<PermisoRuta> findByUsuario(UUID idUsuario);
}
