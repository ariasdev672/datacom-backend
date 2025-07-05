package co.com.datacom.infrastructure.entryPoint.web.validators;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.ElementType.PARAMETER;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

@Target({ FIELD, PARAMETER })
@Retention(RUNTIME)
@Constraint(validatedBy = NoHtmlValidators.class)
@Documented
public @interface NoHtml {
    String message() default "No se permiten codigos html en los campos de entrada";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
