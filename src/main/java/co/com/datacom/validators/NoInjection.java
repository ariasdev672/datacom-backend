package co.com.datacom.validators;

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
@Constraint(validatedBy = InjectionValidator.class)
@Documented
public @interface NoInjection {
    String message() default "Caracteres no permitidos en los campos de entrada";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
