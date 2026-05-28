package co.com.datacom.domain.models.solicitudviaje;

import co.com.datacom.domain.models.solicitudviaje.enums.SolicitudViajeStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SolicitudViaje {
    private String id;
    private String codigo;
    private LocalDate fechaSolicitud;
    private String proyecto;
    private String area;
    private String solicitanteNombre;

    private String tipoSolicitud; // TRANSPORTE, ALOJAMIENTO, AMBOS
    
    private TransporteViaje transporte;
    private HospedajeViaje hospedaje;
    private List<PersonaViaje> personas;
    
    private String motivoViaje;
    private String relacionProyecto;
    
    private SolicitudViajeStatus status;
    private AprobacionesViaje aprobaciones;
    
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
