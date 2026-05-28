package co.com.datacom.dto.access;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Resumen mínimo de un colaborador para el Paso 1 del wizard.
 * Solo expone campos necesarios para identificar visualmente al colaborador,
 * evitando filtrar información sensible (salario, documento, contactos privados).
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CollaboratorSummaryDTO {
    private String id;
    private String fullName;
    private String email;
    private String position;
    private String department;
}
