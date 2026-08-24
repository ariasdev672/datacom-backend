package co.com.datacom.permisson;

import java.util.UUID;


/**
 * PASO 6a — DTO de entrada (lo que el frontend envía en el body).
 * Es una clase "tonta", solo transporta datos del HTTP hacia el
 * controlador. Nunca se usa el dominio (PermisoRuta) directamente
 * en el controlador para no acoplar el HTTP con el dominio.
 */

public class RegistrarPermisoRutaRequest {
    private UUID idUsuario;
    private String ruta;
    private boolean enabled;


    public UUID getIdUsuario() {
        return idUsuario;
    }

    public String getRuta() {
        return ruta;
    }

    public boolean isEnabled() {
        return enabled;
    }
    

    public void setIdUsuario(UUID idUsuario) {
        this.idUsuario = idUsuario;
    }

    public void setRuta(String ruta) {
        this.ruta = ruta;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

}
