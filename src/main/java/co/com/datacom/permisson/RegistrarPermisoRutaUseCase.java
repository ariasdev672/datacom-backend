package co.com.datacom.permisson;


/**
 * PASO 2 — Puerto de ENTRADA ("in").
 * -----------------------------------------------------------------
 * Es solo una interfaz: define QUÉ se puede hacer (registrar un
 * permiso), pero no CÓMO se hace. El controlador REST (paso 6) va a
 * hablar con esta interfaz, no con la clase concreta que la implementa.
 * Así, si mañana cambias la implementación, el controlador no se entera.
 */


public interface RegistrarPermisoRutaUseCase {
    void register(PermisoRuta permisoRuta);
}
