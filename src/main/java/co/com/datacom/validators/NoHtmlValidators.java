package co.com.datacom.validators;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.owasp.html.HtmlPolicyBuilder;
import org.owasp.html.PolicyFactory;
import org.springframework.stereotype.Component;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

@Component
public class NoHtmlValidators implements ConstraintValidator<NoHtml, String> {
    private static final PolicyFactory DISALLOW_ALL = new HtmlPolicyBuilder().toFactory();

    @Override
    public boolean isValid(String value, ConstraintValidatorContext constraintValidatorContext) {
        if (value == null || value.isBlank()) {
            return true;
        }

        String decoded;
        try {
            decoded = URLDecoder.decode(value, StandardCharsets.UTF_8);
        } catch (IllegalArgumentException e) {
            return false;
        }

        String lowerValue = decoded.toLowerCase();
        if (lowerValue.contains("javascript:") ||
                lowerValue.contains("<script") ||
                lowerValue.contains("onerror") ||
                lowerValue.contains("onload") ||
                lowerValue.contains("<img") ||
                lowerValue.contains("<iframe") ||
                lowerValue.contains("data:") ||
                lowerValue.contains("vbscript:") ||
                lowerValue.contains("style=") ||
                lowerValue.contains("onmouseover") ||
                lowerValue.contains("onclick")) {
            return false;
        }

        String sanitized = DISALLOW_ALL.sanitize(decoded);
        sanitized = sanitized.replace("&#64;", "@");

        return sanitized.equals(decoded);
    }
}
