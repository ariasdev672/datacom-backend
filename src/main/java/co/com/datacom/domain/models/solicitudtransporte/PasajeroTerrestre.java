package co.com.datacom.domain.models.solicitudtransporte;

import lombok.*;
import java.util.UUID;

/**
 * Entidad de dominio que representa un pasajero en una solicitud terrestre.
 * Ética: Preservación de la identidad y trazabilidad del personal desplazado.
 */
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PasajeroTerrestre {
    private UUID idPasajero;
    private int numeroPasajero;
    private String nombre;
    private String documento;
    private String cargo;
    private String telefono;
}
