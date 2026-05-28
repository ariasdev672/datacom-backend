package co.com.datacom.infrastructure.drivenAdapter.jpa.solicitudtransporte.data;

import co.com.datacom.domain.models.solicitudtransporte.enums.ClaseVuelo;
import co.com.datacom.domain.models.solicitudtransporte.enums.SolicitudStatus;
import co.com.datacom.domain.models.solicitudtransporte.enums.TipoViaje;
import jakarta.persistence.*;
import lombok.*;
import java.util.UUID;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "solicitudes_transporte_aereo")
public class SolicitudTransporteAereoData {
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

    // Sección B: Información del viaje
    private String ciudadOrigen;
    private String ciudadDestino;
    private LocalDate fechaSalida;
    private LocalDate fechaRegreso;

    @Enumerated(EnumType.STRING)
    private TipoViaje tipoViaje;

    // Sección D: Preferencias
    private String aerolineaPreferida;
    private String horariosPreferidos;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private ClaseVuelo claseVuelo = ClaseVuelo.ECONOMICA;

    // Sección E: Justificación
    @Column(columnDefinition = "TEXT")
    private String motivoViaje;
    
    @Column(columnDefinition = "TEXT")
    private String relacionProyecto;

    // Sección F: Aprobaciones
    private String jefeInmediato;
    private String areaAdministrativa;

    @OneToMany(mappedBy = "solicitud", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PasajeroData> pasajeros;

    @Column(updatable = false)
    private LocalDateTime createdAt;
    
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        if (status == null) status = SolicitudStatus.BORRADOR;
        if (codigo == null) {
            codigo = "STA-" + LocalDate.now().getYear() + "-" + UUID.randomUUID().toString().substring(0, 4).toUpperCase();
        }
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
