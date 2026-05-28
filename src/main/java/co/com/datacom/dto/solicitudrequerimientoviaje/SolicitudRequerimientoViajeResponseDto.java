package co.com.datacom.dto.solicitudrequerimientoviaje;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SolicitudRequerimientoViajeResponseDto {

    private Long id;
    private String codigo;
    /** APROBACION | REVISION | RECHAZADA */
    private String estado;
    private LocalDate fechaSolicitud;
    private String nombreEmpleado;
    private String cedula;
    private String correoElectronico;
    private String celular;
    private String motivoViaje;
    private LocalDate fechaViajeIda;
    private LocalDate fechaRegreso;
    private String lugarRecogida;
    private String horarioSugeridoIda;
    private String rutaIda;
    private String rutaRegreso;
    private String rutaVuelta;
    private boolean pernoctan;
    private String tipoTransporte;
    private String lugarRecogidaRegreso;
    private String horarioSugeridoRegreso;
    private String proyectoCentroCosto;
    private String observaciones;
    private LocalDateTime createdAt;
}
