package co.com.datacom.dto.solicitudtransporte;

import co.com.datacom.domain.models.solicitudtransporte.enums.ClaseVuelo;
import co.com.datacom.domain.models.solicitudtransporte.enums.TipoViaje;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateSolicitudDto {

    private String codigo;

    @NotNull(message = "La fecha es requerida")
    private LocalDate fecha;

    @NotBlank(message = "El proyecto es requerido")
    private String proyecto;

    @NotBlank(message = "El área es requerida")
    private String area;

    @NotBlank(message = "El solicitante es requerido")
    private String solicitante;

    @Valid
    @NotNull(message = "La información del viaje es requerida")
    private ViajeInputDto viaje;

    @NotEmpty(message = "Debe incluir al menos un pasajero")
    @Valid
    private List<PasajeroInputDto> pasajeros;

    @Valid
    private PreferenciasInputDto preferencias;

    @Valid
    @NotNull(message = "La justificación es requerida")
    private JustificacionInputDto justificacion;

    @Valid
    @NotNull(message = "Las aprobaciones son requeridas")
    private AprobacionesInputDto aprobaciones;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ViajeInputDto {
        @NotBlank(message = "La ciudad de origen es requerida")
        private String ciudadOrigen;

        @NotBlank(message = "La ciudad de destino es requerida")
        private String ciudadDestino;

        @NotNull(message = "La fecha de salida es requerida")
        private LocalDate fechaSalida;

        private LocalDate fechaRegreso;

        @NotNull(message = "El tipo de viaje es requerido")
        private TipoViaje tipoViaje;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class PasajeroInputDto {
        @NotBlank(message = "El nombre del pasajero es requerido")
        private String nombre;

        @NotBlank(message = "El documento es requerido")
        @Size(max = 20, message = "El documento no debe exceder los 20 caracteres")
        private String documento;

        @NotNull(message = "La fecha de nacimiento es requerida")
        @Past(message = "La fecha de nacimiento debe ser en el pasado")
        private LocalDate fechaNacimiento;

        @NotBlank(message = "El cargo es requerido")
        private String cargo;

        @NotBlank(message = "El contacto es requerido")
        private String contacto;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class PreferenciasInputDto {
        private String aerolineaPreferida;
        private String horariosPreferidos;
        private ClaseVuelo claseVuelo;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class JustificacionInputDto {
        @NotBlank(message = "El motivo del viaje es requerido")
        @Size(min = 20, message = "El motivo debe tener al menos 20 caracteres")
        private String motivoViaje;

        @NotBlank(message = "La relación con el proyecto es requerida")
        private String relacionProyecto;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class AprobacionesInputDto {
        @NotBlank(message = "El jefe inmediato es requerido")
        private String jefeInmediato;

        private String areaAdministrativa;
    }
}
