package co.com.datacom.domain.models.solicitudtransporte;

import co.com.datacom.domain.models.solicitudtransporte.enums.SolicitudStatus;
import co.com.datacom.domain.models.solicitudtransporte.enums.TipoServicio;
import co.com.datacom.domain.models.solicitudtransporte.enums.TipoVehiculo;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Entidad de dominio para la Solicitud de Transporte Terrestre (STT).
 * Ética: Implementa validación estructural y trazabilidad para la seguridad del transporte.
 */
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SolicitudTransporteTerrestre {
    private UUID idSolicitud;
    private String codigo;
    private LocalDate fecha;
    private String proyecto;
    private String area;
    private String solicitante;
    private SolicitudStatus status;

    // Sección 2: Información del servicio
    private TipoServicio tipoServicio;
    private TipoVehiculo tipoVehiculo;
    
    // El número de personas se calcula dinámicamente desde la lista de pasajeros
    public int getNumeroDePPersonas() {
        return pasajeros != null ? pasajeros.size() : 0;
    }

    // Sección 3: Detalle del transporte
    private String origen;
    private String destino;
    private LocalDateTime fechaHoraSalida;
    private LocalDateTime fechaHoraRegreso;

    // Sección 5: Justificación
    private String motivoTraslado;
    private String relacionProyecto;

    // Sección 6: Aprobaciones
    private String jefeInmediato;
    private String areaAdministrativa;

    // Relaciones
    @Builder.Default
    private List<PasajeroTerrestre> pasajeros = new ArrayList<>();

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public void addPasajero(PasajeroTerrestre pasajero) {
        if (this.pasajeros == null) {
            this.pasajeros = new ArrayList<>();
        }
        pasajero.setNumeroPasajero(this.pasajeros.size() + 1);
        this.pasajeros.add(pasajero);
    }
}
