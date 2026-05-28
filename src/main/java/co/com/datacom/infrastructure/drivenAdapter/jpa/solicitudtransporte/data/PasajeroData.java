package co.com.datacom.infrastructure.drivenAdapter.jpa.solicitudtransporte.data;

import jakarta.persistence.*;
import lombok.*;
import java.util.UUID;
import java.time.LocalDate;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "pasajeros_transporte_aereo")
public class PasajeroData {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID idPasajero;

    private int numeroPasajero;
    private String nombre;
    @Column(length = 20)
    private String documento;
    private LocalDate fechaNacimiento;
    private String cargo;
    private String contacto;

    @ManyToOne
    @JoinColumn(name = "id_solicitud")
    private SolicitudTransporteAereoData solicitud;
}
