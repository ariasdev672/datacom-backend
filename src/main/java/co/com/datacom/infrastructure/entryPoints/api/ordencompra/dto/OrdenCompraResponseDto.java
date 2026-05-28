package co.com.datacom.infrastructure.entryPoints.api.ordencompra.dto;

import co.com.datacom.domain.models.ordencompra.enums.FormaPago;
import co.com.datacom.domain.models.ordencompra.enums.OrdenStatus;
import co.com.datacom.domain.models.proveedor.enums.EstadoProveedor;
import co.com.datacom.domain.models.proveedor.enums.TipoProveedor;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class OrdenCompraResponseDto {
    private String idOrden;
    private String numero;
    private String consecutivo;
    private String descripcionCompra;
    private String areaSolicitante;
    private String comprador;
    private LocalDate fecha;
    private LocalDate fechaEmision;
    private String empresa;
    private String proyecto;
    private OrdenStatus status;
    private Double porcentajeIva;

    private String proveedorId;
    private ProveedorResponseDto proveedor;
    private List<OrdenItemResponseDto> items;
    private CondicionesResponseDto condiciones;

    private String observaciones;
    private String recomendaciones;
    private AprobacionesResponseDto aprobaciones;

    private BigDecimal subtotal;
    private BigDecimal iva;
    private BigDecimal totalOrden;
    private BigDecimal totalPagar;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @Data
    public static class ProveedorResponseDto {
        private String idProveedor;
        private String nombreRazonSocial;
        private String nit;
        private String contactoPrincipal;
        private String telefono;
        private String correo;
        private String direccion;
        private TipoProveedor tipoProveedor;
        private EstadoProveedor estado;

        // Legacy fields
        private String nombre;
        private String email;
    }

    @Data
    public static class OrdenItemResponseDto {
        private String idItem;
        private int numeroItem;
        private String descripcion;
        private String unidad;
        private int cantidad;
        private BigDecimal valorUnitario;
        private BigDecimal valorTotal;
    }

    @Data
    public static class CondicionesResponseDto {
        private FormaPago formaPago;
        private Integer plazoPago;
        private String garantias;
        private String lugarEntrega;
        private LocalDate fechaEntrega;
        private String observaciones;
        private String responsableRecepcion;
        private String contacto;
        private String celular;
    }

    @Data
    public static class AprobacionesResponseDto {
        private String elaboradoPor;
        private String revisadoPor;
        private String aprobadoPor;
    }
}
