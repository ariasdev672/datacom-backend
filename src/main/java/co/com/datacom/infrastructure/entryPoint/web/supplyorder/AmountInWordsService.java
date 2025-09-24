package co.com.datacom.infrastructure.entryPoint.web.supplyorder;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Locale;

/**
 * Convierte montos a texto en español. Intenta usar ICU4J si está disponible.
 */
public class AmountInWordsService {

    private static final Locale ES_CO = new Locale("es", "CO");

    /**
     * Convierte un monto a letras incluyendo centavos como "XX/100".
     * Ej: 1234.56 -> "MIL DOSCIENTOS TREINTA Y CUATRO PESOS CON 56/100"
     */
    public String toSpanishWords(BigDecimal amount) {
        if (amount == null) {
            return "";
        }
        BigDecimal normalized = amount.setScale(2, RoundingMode.HALF_UP);
        long pesos = normalized.longValue();
        int centavos = normalized.remainder(BigDecimal.ONE).movePointRight(2).abs().intValue();

        String pesosWords = formatWithICU4J(pesos);
        if (pesosWords == null || pesosWords.isBlank()) {
            // Fallback mínimo si ICU4J no está disponible
            pesosWords = String.valueOf(pesos);
        }

        String currencyWord = Math.abs(pesos) == 1 ? "PESO" : "PESOS";
        String cents = String.format("%02d", centavos);

        return String.format("%s %s CON %s CENTAVO/S", pesosWords.toUpperCase(), currencyWord, cents);
    }

    private String formatWithICU4J(long value) {
        try {
            Class<?> rbnfClass = Class.forName("com.ibm.icu.text.RuleBasedNumberFormat");
            Field spelOutField = rbnfClass.getField("SPELLOUT");
            int spellout = spelOutField.getInt(null);
            Constructor<?> ctor = rbnfClass.getConstructor(Locale.class, int.class);
            Object rbnf = ctor.newInstance(ES_CO, spellout);
            Method format = rbnfClass.getMethod("format", long.class);
            Object result = format.invoke(rbnf, value);
            return result == null ? null : result.toString();
        } catch (Throwable t) {
            return null;
        }
    }
}
