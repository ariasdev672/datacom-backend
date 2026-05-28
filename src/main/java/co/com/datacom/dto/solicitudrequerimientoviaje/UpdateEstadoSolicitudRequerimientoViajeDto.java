package co.com.datacom.dto.solicitudrequerimientoviaje;

import co.com.datacom.domain.models.solicitudrequerimientoviaje.EstadoSolicitudRequerimientoViaje;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateEstadoSolicitudRequerimientoViajeDto {

    @NotNull
    private EstadoSolicitudRequerimientoViaje estado;
}
