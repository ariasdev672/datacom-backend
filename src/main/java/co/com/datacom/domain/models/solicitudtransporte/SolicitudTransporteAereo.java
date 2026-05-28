package co.com.datacom.domain.models.solicitudtransporte;

import co.com.datacom.domain.models.solicitudtransporte.enums.ClaseVuelo;
import co.com.datacom.domain.models.solicitudtransporte.enums.SolicitudStatus;
import co.com.datacom.domain.models.solicitudtransporte.enums.TipoViaje;
import lombok.*;
import java.util.UUID;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SolicitudTransporteAereo {
    private UUID idSolicitud;
    private String codigo;
    private LocalDate fecha;
    private String proyecto;
    private String area;
    private String solicitante;
    private SolicitudStatus status;

    // Sección B: Información del viaje
    private String ciudadOrigen;
    private String ciudadDestino;
    private LocalDate fechaSalida;
    private LocalDate fechaRegreso;
    private TipoViaje tipoViaje;

    // Sección D: Preferencias
    private String aerolineaPreferida;
    private String horariosPreferidos;
    private ClaseVuelo claseVuelo;

    // Sección E: Justificación
    private String motivoViaje;
    private String relacionProyecto;

    // Sección F: Aprobaciones
    private String jefeInmediato;
    private String areaAdministrativa;

    private List<Pasajero> pasajeros;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
