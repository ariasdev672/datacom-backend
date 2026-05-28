package co.com.datacom.dto.requisicion;

import co.com.datacom.domain.models.requisicion.RequisicionStatus;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateRequisicionStatusDto {

    @NotNull(message = "El status es obligatorio")
    private RequisicionStatus status;
}
