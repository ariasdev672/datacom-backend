package co.com.datacom.infrastructure.entryPoints.api.solicitudviaje.dto;

import co.com.datacom.domain.models.solicitudviaje.enums.SolicitudViajeStatus;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class SolicitudViajeResponseDto {
    private String id;
    private String codigo;
    private LocalDate fechaSolicitud;
    private String proyecto;
    private String area;
    private String solicitanteNombre;
    private String tipoSolicitud;
    
    private TransporteDto transporte;
    private HospedajeDto hospedaje;
    private List<PersonaViajeDto> personas;
    
    private String motivoViaje;
    private String relacionProyecto;
    private SolicitudViajeStatus status;
    private AprobacionesDto aprobaciones;
    
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @Data
    public static class TransporteDto {
        private String origen;
        private String destino;
        private LocalDate fechaSalida;
        private LocalDate fechaRegreso;
        private String tipoTransporte;
        private Integer numeroPersonas;
    }

    @Data
    public static class HospedajeDto {
        private String ciudad;
        private String hotel;
        private LocalDate fechaIngreso;
        private LocalDate fechaSalida;
        private Integer numeroHabitaciones;
        private Integer numeroPersonas;
    }

    @Data
    public static class PersonaViajeDto {
        private String nombre;
        private String documento;
        private String cargo;
        private String telefono;
    }

    @Data
    public static class AprobacionesDto {
        private String solicitante;
        private String jefeInmediato;
        private String areaAdministrativa;
    }
}
