package co.com.datacom.cotizacion.domain.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "cotizacion_items")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ItemCotizacion {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID idItem;

    private String nombreProducto;
    private Integer cantidad;
    private String unidad;
    private BigDecimal valorUnitario;
    private BigDecimal valorTotal;
    private boolean esGanador;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_proveedor")
    private Proveedor proveedor;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_cotizacion")
    @JsonIgnore
    private Cotizacion cotizacion;

    @PrePersist
    @PreUpdate
    public void calculateTotal() {
        if (cantidad != null && valorUnitario != null) {
            this.valorTotal = valorUnitario.multiply(BigDecimal.valueOf(cantidad));
        }
    }
}
