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
public class InjectionValidator implements ConstraintValidator<NoInjection, String> {
    private static final Pattern BLACKLIST_PATTERN = Pattern.compile(
            "(?i)" + // Ignorar mayúsculas/minúsculas
                    "(" +
                    "<[^>]*>|" + // Etiquetas HTML
                    "javascript\\s*:|" + // Protocolo javascript:
                    "data\\s*:|" + // Protocolo data:
                    "vbscript\\s*:|" + // Protocolo vbscript:
                    "(SELECT|INSERT|DELETE|UPDATE|DROP|UNION|EXEC|ALTER|CREATE|TRUNCATE)\\s+" + // Comandos SQL
                    "|[';\\-\\/\\\\]" + // Caracteres especiales peligrosos
                    ")"
    );
    private static final PolicyFactory DISALLOW_ALL = new HtmlPolicyBuilder().toFactory();
    @Override
    public boolean isValid(String value, ConstraintValidatorContext constraintValidatorContext) {
        if (value == null) {
            return true;
        }

        String decoded = "";
        try {
            decoded = URLDecoder.decode(value, StandardCharsets.UTF_8);
        } catch (IllegalArgumentException e) {
            return false;
        }

        // Paso 2: Eliminar todos los espacios (opcional, según requisitos)
        String cleanValue = decoded.replaceAll("\\s+", "");

        // Paso 3: Validar contra patrones peligrosos
        if (BLACKLIST_PATTERN.matcher(cleanValue).find()) {
            return false; // Contenido peligroso detectado
        }

        // Paso 4: Sanitización adicional (opcional)
        String sanitized = Jsoup.clean(cleanValue, Safelist.none());
        return sanitized.equals(cleanValue);
    }
}
