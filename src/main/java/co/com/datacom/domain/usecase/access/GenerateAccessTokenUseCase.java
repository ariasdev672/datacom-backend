package co.com.datacom.domain.usecase.access;

import java.security.SecureRandom;

/**
 * Genera un token de acceso server-side en formato XXXX-XXXX-XXXX-XXXX
 * (4 bloques de 4 caracteres alfanuméricos en mayúscula).
 *
 * IMPORTANTE: el cliente NUNCA debe generar el token; siempre debe pedirlo
 * al backend. Esto garantiza entropía, formato y trazabilidad consistentes.
 */
public class GenerateAccessTokenUseCase {

    private static final String ALPHABET = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789"; // sin 0/O/1/I
    private static final SecureRandom RND = new SecureRandom();

    public String execute() {
        StringBuilder sb = new StringBuilder(19); // 16 chars + 3 separadores
        for (int block = 0; block < 4; block++) {
            if (block > 0) sb.append('-');
            for (int i = 0; i < 4; i++) {
                sb.append(ALPHABET.charAt(RND.nextInt(ALPHABET.length())));
            }
        }
        return sb.toString();
    }
}
