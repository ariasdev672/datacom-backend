package co.com.datacom.dto.supportrequest;

import co.com.datacom.domain.models.supportrequest.enums.EstadoTicket;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para actualizar el estado de un ticket de soporte.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateStatusDto {

    @NotNull(message = "El estado es requerido")
    private EstadoTicket status;
}
