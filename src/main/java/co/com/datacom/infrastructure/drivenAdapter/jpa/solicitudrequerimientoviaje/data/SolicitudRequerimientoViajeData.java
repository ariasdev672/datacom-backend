package co.com.datacom.infrastructure.drivenAdapter.jpa.solicitudrequerimientoviaje.data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

import co.com.datacom.domain.models.solicitudrequerimientoviaje.EstadoSolicitudRequerimientoViaje;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "solicitud_requerimiento_viaje")
public class SolicitudRequerimientoViajeData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 48)
    private String codigo;

    @Column(name = "fecha_solicitud", nullable = false)
    private LocalDate fechaSolicitud;

    @Column(name = "nombre_empleado", nullable = false)
    private String nombreEmpleado;

    @Column(nullable = false)
    private String cedula;

    @Column(name = "correo_electronico", nullable = false)
    private String correoElectronico;

    @Column(nullable = false)
    private String celular;

    @Column(name = "motivo_viaje", nullable = false, length = 500)
    private String motivoViaje;

    @Column(name = "fecha_viaje_ida", nullable = false)
    private LocalDate fechaViajeIda;

    @Column(name = "fecha_regreso", nullable = false)
    private LocalDate fechaRegreso;

    @Column(name = "lugar_recogida", nullable = false)
    private String lugarRecogida;

    @Column(name = "horario_sugerido_ida", nullable = false, length = 16)
    private String horarioSugeridoIda;

    @Column(name = "ruta_ida", nullable = false, length = 500)
    private String rutaIda;

    @Column(name = "ruta_regreso", nullable = false, length = 500)
    private String rutaRegreso;

    @Column(name = "ruta_vuelta", nullable = false, length = 500)
    private String rutaVuelta;

    @Column(nullable = false)
    private boolean pernoctan;

    @Column(name = "tipo_transporte", nullable = false, length = 24)
    private String tipoTransporte;

    @Column(name = "lugar_recogida_regreso", nullable = false)
    private String lugarRecogidaRegreso;

    @Column(name = "horario_sugerido_regreso", nullable = false, length = 16)
    private String horarioSugeridoRegreso;

    @Column(name = "proyecto_centro_costo", nullable = false)
    private String proyectoCentroCosto;

    @Column(columnDefinition = "TEXT")
    private String observaciones;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 32)
    private EstadoSolicitudRequerimientoViaje estado;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    void onCreate() {
        this.createdAt = LocalDateTime.now();
        if (this.estado == null) {
            this.estado = EstadoSolicitudRequerimientoViaje.REVISION;
        }
        if (this.codigo == null || this.codigo.isBlank()) {
            String day = LocalDate.now().format(DateTimeFormatter.BASIC_ISO_DATE);
            long tail = Math.abs(java.util.UUID.randomUUID().getMostSignificantBits() % 1_000_000L);
            this.codigo = "SRV-" + day + "-" + String.format("%06d", tail);
        }
    }
}
