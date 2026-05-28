package co.com.datacom.dto.solicitudtransporte;

import co.com.datacom.domain.models.solicitudtransporte.enums.SolicitudStatus;
import co.com.datacom.domain.models.solicitudtransporte.enums.TipoServicio;
import co.com.datacom.domain.models.solicitudtransporte.enums.TipoVehiculo;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

/**
 * DTO de respuesta para Solicitudes de Transporte Terrestre.
 */
@Data
@Builder
public class SolicitudTerrestreResponseDto {
    private UUID idSolicitud;
    private String codigo;
    private LocalDate fecha;
    private String proyecto;
    private String area;
    private String solicitante;
    private SolicitudStatus status;
    private int numeroDePPersonas;

    private ServicioResponseDto servicio;
    private TransporteResponseDto transporte;
    private List<PasajeroResponseDto> pasajeros;
    private JustificacionResponseDto justificacion;
    private AprobacionesResponseDto aprobaciones;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @Data
    @Builder
    public static class ServicioResponseDto {
        private TipoServicio tipoServicio;
        private TipoVehiculo tipoVehiculo;
    }

    @Data
    @Builder
    public static class TransporteResponseDto {
        private String origen;
        private String destino;
        private LocalDateTime fechaHoraSalida;
        private LocalDateTime fechaHoraRegreso;
    }

    @Data
    @Builder
    public static class PasajeroResponseDto {
        private UUID idPasajero;
        private int numeroPasajero;
        private String nombre;
        private String documento;
        private String cargo;
        private String telefono;
    }

    @Data
    @Builder
    public static class JustificacionResponseDto {
        private String motivoTraslado;
        private String relacionProyecto;
    }

    @Data
    @Builder
    public static class AprobacionesResponseDto {
        private String jefeInmediato;
        private String areaAdministrativa;
    }
}
