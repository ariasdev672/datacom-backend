package co.com.datacom.infrastructure.drivenAdapter.jpa.solicitudviaje.data;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "persona_viaje")
public class PersonaViajeData {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String documento;
    private String cargo;
    private String telefono;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "solicitud_viaje_id")
    private SolicitudViajeData solicitudViaje;
}
