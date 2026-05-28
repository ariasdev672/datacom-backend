package co.com.datacom.infrastructure.drivenAdapter.jpa.solicitudtransporte.data;

import jakarta.persistence.*;
import lombok.*;
import java.util.UUID;

/**
 * Entidad JPA para persistencia de pasajeros terrestres.
 */
@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "pasajeros_transporte_terrestre")
public class PasajeroTerrestreData {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID idPasajero;

    private int numeroPasajero;
    private String nombre;
    private String documento;
    private String cargo;
    private String telefono;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_solicitud")
    private SolicitudTransporteTerrestreData solicitud;
}
