package co.com.datacom.cotizacion.application.dto;

import co.com.datacom.cotizacion.domain.model.CotizacionStatus;
import co.com.datacom.cotizacion.domain.model.FormaPago;
import lombok.Builder;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
@Builder
public class CotizacionResponseDto {
    private UUID idCotizacion;
    private String codigo;
    private String titulo;
    private LocalDate fechaCotizacion;
    private CotizacionStatus status;
    private FormaPago formaPago;
    private Integer plazoDias;
    private String descripcionPago;
    private String observaciones;
    private UUID proveedorGanadorId;
    private List<ProveedorResp> proveedores;
    private List<ItemResp> items;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @Data
    @Builder
    public static class ProveedorResp {
        private UUID idProveedor;
        private String nombre;
        private String nit;
        private String email;
        private String telefono;
    }

    @Data
    @Builder
    public static class ItemResp {
        private UUID idItem;
        private String nombreProducto;
        private int cantidad;
        private String unidad;
        private BigDecimal valorUnitario;
        private BigDecimal valorTotal;
        private boolean esGanador;
        private UUID idProveedor;
    }
}
