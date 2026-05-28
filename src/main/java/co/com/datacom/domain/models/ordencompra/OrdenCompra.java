package co.com.datacom.domain.models.ordencompra;

import co.com.datacom.domain.models.ordencompra.enums.OrdenStatus;
import co.com.datacom.domain.models.proveedor.ProveedorMaestro;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrdenCompra {
    private String idOrden;
    private String consecutivo;         // OC-{YYYY}-{NNN}
    private String descripcionCompra;
    private String areaSolicitante;
    private String comprador;
    private LocalDate fecha;
    private OrdenStatus status;
    private Double porcentajeIva;

    // Referencia al proveedor maestro
    private String proveedorId;
    private ProveedorMaestro proveedor;

    private List<OrdenItem> items;
    private Condiciones condiciones;
    private Aprobaciones aprobaciones;

    // Totales calculados
    private BigDecimal subtotal;
    private BigDecimal iva;
    private BigDecimal totalOrden;

    // Campos legacy (compatibilidad con órdenes existentes)
    private String numero;
    private LocalDate fechaEmision;
    private String empresa;
    private String proyecto;
    private String observaciones;
    private String recomendaciones;
    private BigDecimal totalPagar;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;
    private String updatedBy;
}
