package co.com.datacom.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import java.io.Serializable;
import java.util.UUID;

@Entity
@Table(name = "puesto_trabajo")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class PuestoTrabajo implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "id", updatable = false, nullable = false, length = 36)
    private String id;

    @Column(name = "nombre_cargo", nullable = false, length = 200)
    private String nombreCargo;

    @Column(name = "codigo_cargo", nullable = false, length = 50, unique = true)
    private String codigoCargo;

    @Column(name = "descripcion", length = 1000)
    private String descripcion;

    @Column(name = "area", length = 100)
    private String area;

    @Column(name = "nivel_jerarquico", length = 100)
    private String nivelJerarquico;

    @Column(name = "tipo_contrato", length = 100)
    private String tipoContrato;

    @Column(name = "estado", length = 20)
    private String estado; // ACTIVO | INACTIVO

    @Column(name = "fecha_creacion")
    private String fechaCreacion;

    @PrePersist
    public void prePersist() {
        if (this.id == null) {
            this.id = UUID.randomUUID().toString();
        }
        if (this.estado == null) {
            this.estado = "ACTIVO";
        }
        if (this.fechaCreacion == null) {
            this.fechaCreacion = java.time.LocalDate.now().toString();
        }
    }
}
