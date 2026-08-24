package co.com.datacom.infrastructure.drivenAdapter.jpa.supplyrequest.data;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "supply_request_products")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SupplyRequestProductData {

    @Id
    @Column(name = "id", length = 50)
    private String id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id", nullable = false)
    private SupplyRequestProjectData projectData;

    @Column(name = "descripcion", length = 200)
    private String descripcion;

    @Column(name = "cantidad")
    private Double cantidad;

    @Column(name = "unidad_medida", length = 50)
    private String unidadMedida;

    @Column(name = "valor_unitario", precision = 15, scale = 2)
    private BigDecimal valorUnitario;

    @Column(name = "fecha_inicio")
    private LocalDate fechaInicio;

    @Column(name = "fecha_fin")
    private LocalDate fechaFin;
}
