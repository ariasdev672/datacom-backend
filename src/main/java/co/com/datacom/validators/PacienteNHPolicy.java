package co.com.datacom.validators;

import java.util.regex.Pattern;
import org.owasp.html.HtmlPolicyBuilder;
import org.owasp.html.PolicyFactory;

public class PacienteNHPolicy {
    // Letras, espacios y acentos para nombres y apellidos
    private static final Pattern LETRAS_Y_ESPACIOS = Pattern.compile("^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]*$");

    // Solo números para edad, teléfono, celular, etc.
    private static final Pattern SOLO_NUMEROS = Pattern.compile("^[0-9]+$");

    // Alfanumérico sin caracteres especiales para códigos
    private static final Pattern ALFANUMERICO_SIN_ESPECIALES = Pattern.compile("^[a-zA-Z0-9]+$");

    // Email validado con patrón simple (se recomienda validar con @Email en Bean Validation)
    private static final Pattern EMAIL_SIMPLE = Pattern.compile("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$");

    // Política para bloquear TODO HTML (no permitir etiquetas ni atributos)
    private static final PolicyFactory NO_HTML_POLICY = new HtmlPolicyBuilder()
            .toFactory();

    // Política para limpiar texto plano (elimina cualquier etiqueta HTML)
    private static final PolicyFactory LIMPIAR_TEXTO = new HtmlPolicyBuilder()
            .allowElements() // no permite ningún elemento HTML
            .allowUrlProtocols()
            .toFactory();

    // Método para validar texto con patrón y sanitizar con política
    public static boolean validarTextoPlano(String valor, Pattern patron) {
        if (valor == null) return false;
        if (!patron.matcher(valor).matches()) return false;

        String limpio = LIMPIAR_TEXTO.sanitize(valor);
        return limpio.equals(valor);
    }

    // Validar email con patrón y sanitización
    public static boolean validarEmail(String email) {
        if (email == null) return false;
        if (!EMAIL_SIMPLE.matcher(email).matches()) return false;

        String limpio = LIMPIAR_TEXTO.sanitize(email);
        return limpio.equals(email);
    }

    // Validar número (edad, teléfono, celular)
    public static boolean validarNumero(String valor) {
        if (valor == null) return false;
        if (!SOLO_NUMEROS.matcher(valor).matches()) return false;

        String limpio = LIMPIAR_TEXTO.sanitize(valor);
        return limpio.equals(valor);
    }

    // Validar código alfanumérico sin especiales
    public static boolean validarCodigo(String valor) {
        if (valor == null) return true; // si es opcional
        if (!ALFANUMERICO_SIN_ESPECIALES.matcher(valor).matches()) return false;

        String limpio = LIMPIAR_TEXTO.sanitize(valor);
        return limpio.equals(valor);
    }

    // Validar nombre o apellido
    public static boolean validarNombreApellido(String valor) {
        if (valor == null) return false;
        if (!LETRAS_Y_ESPACIOS.matcher(valor).matches()) return false;

        String limpio = LIMPIAR_TEXTO.sanitize(valor);
        return limpio.equals(valor);
    }
}
