package co.com.datacom.validators;

import co.com.datacom.dto.requisicion.CreateRequisicionDto;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

/**
 * Validates that fechaEntrega is not before fechaSolicitud.
 * Both null values are tolerated here — @NotNull handles null checks separately.
 */
public class FechaEntregaValidator implements ConstraintValidator<ValidFechaEntrega, CreateRequisicionDto> {

    @Override
    public boolean isValid(CreateRequisicionDto dto, ConstraintValidatorContext context) {
        if (dto.getFechaSolicitud() == null || dto.getFechaEntrega() == null) {
            // @NotNull will handle null cases — skip cross-field check
            return true;
        }
        boolean valid = !dto.getFechaEntrega().isBefore(dto.getFechaSolicitud());
        if (!valid) {
            // Attach the error to the specific field for cleaner fieldErrors output
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate(
                    "La fecha de entrega debe ser igual o posterior a la fecha de solicitud")
                    .addPropertyNode("fechaEntrega")
                    .addConstraintViolation();
        }
        return valid;
    }
}
