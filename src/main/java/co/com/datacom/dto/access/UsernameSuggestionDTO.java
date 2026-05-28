package co.com.datacom.dto.access;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Sugerencia de username basada en el nombre del colaborador.
 * - primary: forma preferida (primernombre.apellido)
 * - alternative: variante con inicial (n.apellido) si la primaria está tomada
 * - available: si la sugerencia primaria está disponible
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UsernameSuggestionDTO {
    private String primary;
    private String alternative;
    private boolean available;
}
