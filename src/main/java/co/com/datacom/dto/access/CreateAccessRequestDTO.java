package co.com.datacom.dto.access;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Petición para crear un nuevo acceso de colaborador.
 *
 * Validaciones obligatorias:
 * - Username: 3..80 chars, solo letras, números, "." y "_"
 * - Password: mínimo 8, debe incluir mayúscula, número y carácter especial
 * - AccessToken: formato XXXX-XXXX-XXXX-XXXX (opcional al crear, pero recomendado)
 * - CollaboratorId: requerido (apunta a colaboradores.id)
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateAccessRequestDTO {

    @NotBlank(message = "El colaborador es requerido")
    private String collaboratorId;

    @NotBlank(message = "El username es requerido")
    @Size(min = 3, max = 80, message = "El username debe tener entre 3 y 80 caracteres")
    @Pattern(
            regexp = "^[a-z0-9._]+$",
            message = "El username solo puede contener letras minúsculas, números, puntos y guiones bajos"
    )
    private String username;

    @NotBlank(message = "La contraseña es requerida")
    @Size(min = 8, max = 100, message = "La contraseña debe tener al menos 8 caracteres")
    @Pattern(
            regexp = "^(?=.*[A-Z])(?=.*\\d)(?=.*[!@#$%^&*]).+$",
            message = "La contraseña debe incluir mayúscula, número y carácter especial"
    )
    private String password;

    @Pattern(
            regexp = "^[A-Z0-9]{4}-[A-Z0-9]{4}-[A-Z0-9]{4}-[A-Z0-9]{4}$",
            message = "El token debe tener formato XXXX-XXXX-XXXX-XXXX"
    )
    private String accessToken;

    @NotNull
    private Boolean active;

    @NotNull
    private Boolean forcePasswordChange;

    @NotNull
    private Boolean sendWelcomeEmail;

    @NotNull
    private Boolean requireMfa;
}
