package co.com.datacom.permisson;

import java.util.UUID;

/**
 * PASO 1 — El "corazón" del negocio.
 * -----------------------------------------------------------------
 * Esta clase NO sabe nada de Spring, ni de Hibernate, ni de bases de
 * datos. Es una clase Java normal (POJO) que representa la idea de
 * negocio: "el usuario X tiene (o no) permiso sobre la ruta Y".
 *
 * Esto es la base de la arquitectura hexagonal: el dominio no depende
 * de ninguna tecnología externa, así que si mañana cambias de Hibernate
 * a otra cosa, esta clase NO se toca.
 */

public class PermisoRuta {
    private final UUID idUsuario;
    private final String ruta;
    private final boolean enabled;



    public PermisoRuta(UUID idUsuario, String ruta, boolean enabled) {
        this.idUsuario = idUsuario;
        this.ruta = ruta;
        this.enabled = enabled;
    }


    public UUID getIdUsuario() {
        return idUsuario;
    }

    public String getRuta() {
        return ruta;
    }

    public boolean isEnabled() {
        return enabled;
    }
}
