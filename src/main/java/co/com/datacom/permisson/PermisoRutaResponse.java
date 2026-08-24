package co.com.datacom.permisson;

public class PermisoRutaResponse {

    private final String ruta;
    
    private final boolean enabled;

    public PermisoRutaResponse(String ruta, boolean enabled) {
        this.ruta = ruta;
        this.enabled = enabled;
    }

    public String getRuta() {
        return ruta;
    }


    public boolean isEnabled() {
        return enabled;
    }
}
