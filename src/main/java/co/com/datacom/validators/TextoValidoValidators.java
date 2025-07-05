package co.com.datacom.validators;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.stereotype.Component;

@Component
public class TextoValidoValidators implements ConstraintValidator<TextoValido, String> {

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        return PacienteNHPolicy.validarNombreApellido(value);
    }
}
