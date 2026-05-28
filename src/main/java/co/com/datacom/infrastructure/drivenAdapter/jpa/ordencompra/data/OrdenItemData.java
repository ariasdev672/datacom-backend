package co.com.datacom.infrastructure.drivenAdapter.jpa.ordencompra.data;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.JoinColumn;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "orden_item")
public class OrdenItemData {
    @Id
    private String idItem;

    private int numeroItem;
    private String descripcion;
    private String unidad;
    private int cantidad;
    private BigDecimal valorUnitario;
    private BigDecimal valorTotal;

    @ManyToOne
    @JoinColumn(name = "orden_id", nullable = false)
    private OrdenCompraData ordenCompra;
}
