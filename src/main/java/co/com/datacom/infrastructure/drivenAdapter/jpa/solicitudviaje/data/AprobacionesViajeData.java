package co.com.datacom.infrastructure.drivenAdapter.jpa.solicitudviaje.data;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Embeddable
public class AprobacionesViajeData {
    private String solicitante;
    private String jefeInmediato;
    private String areaAdministrativa;
}
