package co.com.datacom.dto.supportrequest;

import co.com.datacom.domain.models.supportrequest.enums.TipoSolicitud;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * DTO de entrada para crear una solicitud de soporte.
 * Aplica validaciones de Bean Validation para asegurar
 * la integridad de los datos ingresados por el usuario.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateSupportRequestDto {

    @NotBlank(message = "El nombre es requerido")
    @Size(min = 3, message = "El nombre debe tener al menos 3 caracteres")
    private String name;

    @NotBlank(message = "El correo electrónico es requerido")
    @Email(message = "El correo no tiene un formato válido")
    private String email;

    @Pattern(regexp = "^[0-9+\\s\\-]{7,15}$", message = "El teléfono debe contener solo números, +, espacios y guiones (7-15 caracteres)")
    private String phone;

    @NotNull(message = "El tipo de solicitud es requerido")
    private TipoSolicitud type;

    @NotBlank(message = "El asunto es requerido")
    @Size(max = 100, message = "El asunto no debe exceder los 100 caracteres")
    private String subject;

    @NotBlank(message = "La descripción es requerida")
    @Size(min = 10, message = "La descripción debe tener al menos 10 caracteres")
    private String description;

    @NotNull(message = "La fecha es requerida")
    private LocalDate date;
}
