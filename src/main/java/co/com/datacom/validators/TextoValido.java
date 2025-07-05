package co.com.datacom.validators;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = TextoValidoValidators.class)
@Target({ ElementType.FIELD })
@Retention(RetentionPolicy.RUNTIME)
public @interface TextoValido {
    String message() default "Nombre inválido";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
