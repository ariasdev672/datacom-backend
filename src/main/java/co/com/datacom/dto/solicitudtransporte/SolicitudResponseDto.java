package co.com.datacom.dto.solicitudtransporte;

import co.com.datacom.domain.models.solicitudtransporte.enums.ClaseVuelo;
import co.com.datacom.domain.models.solicitudtransporte.enums.SolicitudStatus;
import co.com.datacom.domain.models.solicitudtransporte.enums.TipoViaje;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SolicitudResponseDto {
    private UUID idSolicitud;
    private String codigo;
    private LocalDate fecha;
    private String proyecto;
    private String area;
    private String solicitante;
    private SolicitudStatus status;

    private ViajeDto viaje;
    private List<PasajeroResponseDto> pasajeros;
    private PreferenciasDto preferencias;
    private JustificacionDto justificacion;
    private AprobacionesDto aprobaciones;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ViajeDto {
        private String ciudadOrigen;
        private String ciudadDestino;
        private LocalDate fechaSalida;
        private LocalDate fechaRegreso;
        private TipoViaje tipoViaje;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class PasajeroResponseDto {
        private UUID idPasajero;
        private int numeroPasajero;
        private String nombre;
        private String documento;
        private LocalDate fechaNacimiento;
        private String cargo;
        private String contacto;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class PreferenciasDto {
        private String aerolineaPreferida;
        private String horariosPreferidos;
        private ClaseVuelo claseVuelo;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class JustificacionDto {
        private String motivoViaje;
        private String relacionProyecto;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class AprobacionesDto {
        private String jefeInmediato;
        private String areaAdministrativa;
    }
}
