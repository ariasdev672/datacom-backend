package co.com.datacom.validators;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

/**
 * Custom constraint: verifies that fechaEntrega >= fechaSolicitud.
 * Applied at class level on CreateRequisicionDto.
 */
@Documented
@Constraint(validatedBy = FechaEntregaValidator.class)
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidFechaEntrega {
    String message() default "La fecha de entrega debe ser igual o posterior a la fecha de solicitud";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
