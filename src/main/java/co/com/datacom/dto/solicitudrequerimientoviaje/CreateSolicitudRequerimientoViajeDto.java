package co.com.datacom.dto.solicitudrequerimientoviaje;

import java.time.LocalDate;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CreateSolicitudRequerimientoViajeDto {

    @NotNull
    private LocalDate fechaSolicitud;

    @NotBlank
    @Size(max = 200)
    private String nombreEmpleado;

    @NotBlank
    @Size(max = 32)
    private String cedula;

    @NotBlank
    @Email
    @Size(max = 160)
    private String correoElectronico;

    @NotBlank
    @Size(max = 32)
    private String celular;

    @NotBlank
    @Size(max = 500)
    private String motivoViaje;

    @NotNull
    private LocalDate fechaViajeIda;

    @NotNull
    private LocalDate fechaRegreso;

    @NotBlank
    @Size(max = 300)
    private String lugarRecogida;

    /** Formato recomendado HH:mm */
    @NotBlank
    @Size(max = 16)
    private String horarioSugeridoIda;

    @NotBlank
    @Size(max = 500)
    private String rutaIda;

    @NotBlank
    @Size(max = 500)
    private String rutaRegreso;

    @NotBlank
    @Size(max = 500)
    private String rutaVuelta;

    private boolean pernoctan;

    /** TERRESTRE o AEREO */
    @NotBlank
    @Pattern(regexp = "TERRESTRE|AEREO", message = "tipoTransporte debe ser TERRESTRE o AEREO")
    private String tipoTransporte;

    @NotBlank
    @Size(max = 300)
    private String lugarRecogidaRegreso;

    @NotBlank
    @Size(max = 16)
    private String horarioSugeridoRegreso;

    @NotBlank
    @Size(max = 300)
    private String proyectoCentroCosto;

    private String observaciones;
}
