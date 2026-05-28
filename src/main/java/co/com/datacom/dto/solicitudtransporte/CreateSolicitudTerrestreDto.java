package co.com.datacom.dto.solicitudtransporte;

import co.com.datacom.domain.models.solicitudtransporte.enums.TipoServicio;
import co.com.datacom.domain.models.solicitudtransporte.enums.TipoVehiculo;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO para la creación de Solicitudes de Transporte Terrestre.
 * Ética: Implementa validaciones estrictas para garantizar la integridad de la operación.
 */
@Data
public class CreateSolicitudTerrestreDto {

    private String codigo;

    @NotNull(message = "La fecha es obligatoria")
    private LocalDate fecha;

    @NotBlank(message = "El proyecto es obligatorio")
    private String proyecto;

    @NotBlank(message = "El área es obligatoria")
    private String area;

    @NotBlank(message = "El solicitante es obligatorio")
    private String solicitante;

    @Valid
    @NotNull(message = "La información del servicio es obligatoria")
    private ServicioDto servicio;

    @Valid
    @NotNull(message = "El detalle del transporte es obligatorio")
    private TransporteDto transporte;

    @NotEmpty(message = "Debe incluir al menos un pasajero")
    private List<@Valid PasajeroDto> pasajeros;

    @Valid
    @NotNull(message = "La justificación es obligatoria")
    private JustificacionDto justificacion;

    @Valid
    @NotNull(message = "Las aprobaciones son obligatorias")
    private AprobacionesDto aprobaciones;

    @Data
    public static class ServicioDto {
        @NotNull(message = "El tipo de servicio es obligatorio")
        private TipoServicio tipoServicio;

        @NotNull(message = "El tipo de vehículo es obligatorio")
        private TipoVehiculo tipoVehiculo;
    }

    @Data
    public static class TransporteDto {
        @NotBlank(message = "El origen es obligatorio")
        private String origen;

        @NotBlank(message = "El destino es obligatorio")
        private String destino;

        @NotNull(message = "La fecha y hora de salida es obligatoria")
        @Future(message = "La fecha de salida debe ser en el futuro")
        private LocalDateTime fechaHoraSalida;

        private LocalDateTime fechaHoraRegreso;
    }

    @Data
    public static class PasajeroDto {
        @NotBlank(message = "El nombre del pasajero es obligatorio")
        private String nombre;

        @NotBlank(message = "El documento es obligatorio")
        private String documento;

        @NotBlank(message = "El cargo es obligatorio")
        private String cargo;

        private String telefono;
    }

    @Data
    public static class JustificacionDto {
        @NotBlank(message = "El motivo del traslado es obligatorio")
        @Size(min = 20, message = "El motivo debe tener al menos 20 caracteres")
        private String motivoTraslado;

        @NotBlank(message = "La relación con el proyecto es obligatoria")
        private String relacionProyecto;
    }

    @Data
    public static class AprobacionesDto {
        @NotBlank(message = "El jefe inmediato es obligatorio")
        private String jefeInmediato;

        @NotBlank(message = "El área administrativa es obligatoria")
        private String areaAdministrativa;
    }
}
