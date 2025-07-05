package co.com.datacom.infrastructure.entryPoint.web.validators;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.owasp.html.HtmlPolicyBuilder;
import org.owasp.html.PolicyFactory;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

public class NoHtmlValidators implements ConstraintValidator<NoHtml, String> {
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

        String sanitized = DISALLOW_ALL.sanitize(decoded);
        sanitized = sanitized.replace("&#64;", "@");
        return sanitized.equals(decoded);
    }
}
