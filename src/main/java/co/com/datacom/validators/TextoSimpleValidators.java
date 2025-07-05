package co.com.datacom.validators;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.jsoup.Jsoup;
import org.jsoup.safety.Safelist;
import org.owasp.html.HtmlPolicyBuilder;
import org.owasp.html.PolicyFactory;
import org.springframework.stereotype.Component;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.regex.Pattern;
@Component
public class TextoSimpleValidators implements ConstraintValidator<TextoSimple, String> {
    private static final Pattern BLACKLIST_PATTERN = Pattern.compile("^[a-zA-Z0-9 áéíóúÁÉÍÓÚñÑ.,-]*$");
    private static final PolicyFactory DISALLOW_ALL = new HtmlPolicyBuilder().toFactory();
    @Override
    public boolean isValid(String value, ConstraintValidatorContext constraintValidatorContext) {
        if (value == null) {
            return true;
        }
        // Paso 3: Validar contra patrones peligrosos
        if (!BLACKLIST_PATTERN.matcher(value).matches()) {
            return false; // Contenido peligroso
        }

        // Paso 4: Sanitización adicional (opcional)
        String sanitized = Jsoup.clean(value, Safelist.none());
        return sanitized.equals(value);
    }
}
