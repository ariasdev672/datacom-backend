package co.com.datacom.domain.models.solicitudviaje;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AprobacionesViaje {
    private String solicitante;
    private String jefeInmediato;
    private String areaAdministrativa;
}
