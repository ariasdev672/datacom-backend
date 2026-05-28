package co.com.datacom.infrastructure.drivenAdapter.jpa.ordencompra.data;

import co.com.datacom.domain.models.ordencompra.enums.OrdenStatus;
import co.com.datacom.infrastructure.drivenAdapter.jpa.proveedor.data.ProveedorMaestroData;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "orden_compra")
public class OrdenCompraData {
    @Id
    private String idOrden;

    @Column(unique = true)
    private String numero;

    @Column(unique = true)
    private String consecutivo;

    @Column(name = "descripcion_compra", length = 2000)
    private String descripcionCompra;

    @Column(name = "area_solicitante")
    private String areaSolicitante;

    private String comprador;

    private LocalDate fecha;
    private LocalDate fechaEmision;
    private String empresa;
    private String proyecto;

    @Enumerated(EnumType.STRING)
    private OrdenStatus status;

    private Double porcentajeIva;

    // FK al proveedor maestro
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "proveedor_id")
    private ProveedorMaestroData proveedorMaestro;

    // Proveedor embebido (legacy)
    @Embedded
    private ProveedorData proveedor;

    @Embedded
    private CondicionesData condiciones;

    @Embedded
    private AprobacionesData aprobaciones;

    @OneToMany(mappedBy = "ordenCompra", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrdenItemData> items = new ArrayList<>();

    @Column(length = 2000)
    private String observaciones;

    @Column(length = 2000)
    private String recomendaciones;

    private BigDecimal subtotal;
    private BigDecimal iva;
    private BigDecimal totalPagar;
    private BigDecimal totalOrden;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;
    private String updatedBy;

    public void addItems(List<OrdenItemData> newItems) {
        if (this.items == null) {
            this.items = new ArrayList<>();
        } else {
            this.items.clear();
        }
        if (newItems != null) {
            newItems.forEach(item -> {
                item.setOrdenCompra(this);
                this.items.add(item);
            });
        }
    }
}
