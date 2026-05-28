package co.com.datacom.infrastructure.drivenAdapter.jpa.solicitudtransporte.data;

import co.com.datacom.domain.models.solicitudtransporte.enums.SolicitudStatus;
import co.com.datacom.domain.models.solicitudtransporte.enums.TipoServicio;
import co.com.datacom.domain.models.solicitudtransporte.enums.TipoVehiculo;
import jakarta.persistence.*;
import lombok.*;
import java.util.UUID;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Entidad JPA para la persistencia de Solicitudes de Transporte Terrestre.
 */
@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "solicitudes_transporte_terrestre")
public class SolicitudTransporteTerrestreData {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID idSolicitud;

    @Column(unique = true, nullable = false)
    private String codigo;

    private LocalDate fecha;
    private String proyecto;
    private String area;
    private String solicitante;

    @Enumerated(EnumType.STRING)
    private SolicitudStatus status;

    // Sección 2: Información del servicio
    @Enumerated(EnumType.STRING)
    private TipoServicio tipoServicio;

    @Enumerated(EnumType.STRING)
    private TipoVehiculo tipoVehiculo;

    // Sección 3: Detalle del transporte
    private String origen;
    private String destino;
    private LocalDateTime fechaHoraSalida;
    private LocalDateTime fechaHoraRegreso;

    // Sección 5: Justificación
    @Column(columnDefinition = "TEXT")
    private String motivoTraslado;

    @Column(columnDefinition = "TEXT")
    private String relacionProyecto;

    // Sección 6: Aprobaciones
    private String jefeInmediato;
    private String areaAdministrativa;

    @OneToMany(mappedBy = "solicitud", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PasajeroTerrestreData> pasajeros;

    @Column(updatable = false)
    private LocalDateTime createdAt;
    
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        if (status == null) status = SolicitudStatus.BORRADOR;
        if (codigo == null) {
            codigo = "STT-" + LocalDate.now().getYear() + "-" + UUID.randomUUID().toString().substring(0, 4).toUpperCase();
        }
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
