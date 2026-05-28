package co.com.datacom.dto.requisicion;

import co.com.datacom.validators.ValidFechaEntrega;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ValidFechaEntrega
public class CreateRequisicionDto {


    @NotBlank(message = "El nombre del proyecto es obligatorio")
    private String proyecto;

    @NotBlank(message = "La línea de acción es obligatoria")
    private String lineaAccion;

    private String mandato;

    @NotBlank(message = "El municipio es obligatorio")
    private String municipio;

    @NotNull(message = "La fecha de solicitud es obligatoria")
    private LocalDate fechaSolicitud;

    @NotBlank(message = "El lugar de entrega es obligatorio")
    private String lugarEntrega;

    @NotNull(message = "La fecha de entrega es obligatoria")
    private LocalDate fechaEntrega;

    @NotBlank(message = "El nombre del solicitante es obligatorio")
    private String solicitante;

    @NotBlank(message = "La justificación es obligatoria")
    @Size(min = 20, message = "La justificación debe tener al menos 20 caracteres")
    private String justificacion;

    private String recomendaciones;

    @NotEmpty(message = "La requisición debe tener al menos un ítem")
    @Valid
    private List<CreateRequisicionItemDto> items;
}
