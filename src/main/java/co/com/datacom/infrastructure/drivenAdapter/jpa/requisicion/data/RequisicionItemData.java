package co.com.datacom.infrastructure.drivenAdapter.jpa.requisicion.data;

import co.com.datacom.infrastructure.drivenAdapter.jpa.common.AuditField;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;

@Entity
@lombok.EqualsAndHashCode(callSuper=true)
@Table(name = "requisicion_items")
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class RequisicionItemData extends AuditField {

    @Column(name = "numero_item")
    private int numeroItem;

    @Column(name = "detalle", columnDefinition = "TEXT", nullable = false)
    private String detalle;

    @Column(name = "unidad", length = 50, nullable = false)
    private String unidad;

    @Column(name = "cantidad", nullable = false)
    private int cantidad;

    @Column(name = "precio_unitario", precision = 15, scale = 2, nullable = false)
    private BigDecimal precioUnitario;

    @Column(name = "total_item", precision = 15, scale = 2)
    private BigDecimal totalItem;

    @ManyToOne(optional = false)
    @JoinColumn(name = "requisicion_id", nullable = false)
    private RequisicionData requisicionData;
}
