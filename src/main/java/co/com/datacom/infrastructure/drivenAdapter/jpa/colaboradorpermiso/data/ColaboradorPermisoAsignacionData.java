package co.com.datacom.infrastructure.drivenAdapter.jpa.colaboradorpermiso.data;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "colaborador_permiso_asignacion")
public class ColaboradorPermisoAsignacionData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "colaborador_id", nullable = false, length = 36)
    private String colaboradorId;

    @Column(name = "departamento_id", nullable = false)
    private Long departamentoId;

    @Column(name = "permiso_compras", nullable = false)
    private boolean permisoCompras;

    @Column(name = "permiso_aprobaciones", nullable = false)
    private boolean permisoAprobaciones;

    @Column(name = "permiso_creacion_usuarios", nullable = false)
    private boolean permisoCreacionUsuarios;

    @Column(name = "permiso_eliminacion_usuarios", nullable = false)
    private boolean permisoEliminacionUsuarios;

    @Column(name = "permiso_eliminacion_compras", nullable = false)
    private boolean permisoEliminacionCompras;

    @Column(name = "permiso_eliminacion_solicitudes", nullable = false)
    private boolean permisoEliminacionSolicitudes;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    void onCreate() {
        LocalDateTime now = LocalDateTime.now();
        this.createdAt = now;
        this.updatedAt = now;
    }
}
