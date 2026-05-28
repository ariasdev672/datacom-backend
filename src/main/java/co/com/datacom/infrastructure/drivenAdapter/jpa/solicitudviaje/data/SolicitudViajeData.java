package co.com.datacom.infrastructure.drivenAdapter.jpa.solicitudviaje.data;

import co.com.datacom.domain.models.solicitudviaje.enums.SolicitudViajeStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "solicitud_viaje")
public class SolicitudViajeData {
    @Id
    private String id;

    @Column(unique = true, nullable = false)
    private String codigo;

    private LocalDate fechaSolicitud;
    private String proyecto;
    private String area;
    private String solicitanteNombre;

    private String tipoSolicitud;

    @Embedded
    private TransporteViajeData transporte;

    @Embedded
    private HospedajeViajeData hospedaje;

    @OneToMany(mappedBy = "solicitudViaje", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PersonaViajeData> personas = new ArrayList<>();

    @Column(length = 2000)
    private String motivoViaje;
    
    @Column(length = 2000)
    private String relacionProyecto;

    @Enumerated(EnumType.STRING)
    private SolicitudViajeStatus status;

    @Embedded
    private AprobacionesViajeData aprobaciones;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @PrePersist
    public void prePersist() {
        if (this.id == null) {
            this.id = java.util.UUID.randomUUID().toString();
        }
        if (this.codigo == null) {
            this.codigo = "SV-" + LocalDate.now().getYear() + "-" + java.util.UUID.randomUUID().toString().substring(0, 4).toUpperCase();
        }
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    public void addPersonas(List<PersonaViajeData> newPersonas) {
        if (this.personas == null) {
            this.personas = new ArrayList<>();
        } else {
            this.personas.clear();
        }
        if (newPersonas != null) {
            newPersonas.forEach(persona -> {
                persona.setSolicitudViaje(this);
                this.personas.add(persona);
            });
        }
    }
}
