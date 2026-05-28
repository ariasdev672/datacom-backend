package co.com.datacom.infrastructure.entryPoints.api.ordencompra.dto;

import co.com.datacom.domain.models.ordencompra.enums.FormaPago;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Data
public class CreateOrdenCompraDto {

    // Nuevo flujo con proveedorId FK
    private String proveedorId;

    @NotBlank(message = "La descripción de la compra es obligatoria")
    private String descripcionCompra;

    @NotBlank(message = "El área solicitante es obligatoria")
    private String areaSolicitante;

    @NotBlank(message = "El comprador es obligatorio")
    private String comprador;

    @NotNull(message = "La fecha es obligatoria")
    private LocalDate fecha;

    @NotNull(message = "El porcentaje de IVA es obligatorio")
    @Min(value = 0, message = "El porcentaje mínimo es 0")
    @Max(value = 100, message = "El porcentaje máximo es 100")
    private Double porcentajeIva;

    @Valid
    @NotEmpty(message = "La orden debe tener al menos un ítem")
    private List<OrdenItemDto> items;

    @Valid
    @NotNull(message = "Las condiciones son obligatorias")
    private CondicionesDto condiciones;

    @Valid
    @NotNull(message = "Las aprobaciones son obligatorias")
    private AprobacionesDto aprobaciones;

    // Campos legacy (opcionales para compatibilidad)
    private String numero;
    private LocalDate fechaEmision;
    private String empresa;
    private String proyecto;
    private String observaciones;
    private String recomendaciones;

    // Proveedor embebido legacy (cuando no hay FK)
    @Valid
    private ProveedorDto proveedor;

    @Data
    public static class ProveedorDto {
        @NotBlank(message = "El nombre del proveedor es obligatorio")
        private String nombre;

        @NotBlank(message = "El NIT del proveedor es obligatorio")
        private String nit;

        private String direccion;

        private String telefono;

        private String email;
    }

    @Data
    public static class OrdenItemDto {
        @NotBlank(message = "La descripción es obligatoria")
        private String descripcion;

        @NotBlank(message = "La unidad es obligatoria")
        private String unidad;

        @Min(value = 1, message = "La cantidad mínima es 1")
        private int cantidad;

        @NotNull(message = "El valor unitario es obligatorio")
        @DecimalMin(value = "0.01", message = "El valor unitario debe ser mayor a 0")
        private BigDecimal valorUnitario;
    }

    @Data
    public static class CondicionesDto {
        @NotNull(message = "La forma de pago es obligatoria")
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
    public static class AprobacionesDto {
        @NotBlank(message = "El elaborador es obligatorio")
        private String elaboradoPor;

        private String revisadoPor;
        private String aprobadoPor;
    }
}
