package co.com.datacom.dto.access;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Token generado por el backend en formato XXXX-XXXX-XXXX-XXXX.
 * El cliente NO debe generar tokens — siempre debe pedirlos al servidor.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GeneratedTokenDTO {
    private String token;
}
