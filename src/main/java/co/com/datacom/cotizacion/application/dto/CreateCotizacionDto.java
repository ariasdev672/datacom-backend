package co.com.datacom.cotizacion.application.dto;

import co.com.datacom.cotizacion.domain.model.FormaPago;
import jakarta.validation.constraints.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Data
public class CreateCotizacionDto {
    @NotBlank(message = "El código es requerido")
    private String codigo;

    @NotBlank(message = "El título es requerido")
    private String titulo;

    @NotNull(message = "La fecha es requerida")
    private LocalDate fechaCotizacion;

    @NotEmpty(message = "Se requieren al menos 2 proveedores")
    @Size(min = 2, message = "Mínimo 2 proveedores para comparar")
    private List<ProveedorDto> proveedores;

    @NotEmpty(message = "Se requiere al menos 1 ítem")
    private List<ItemDto> items;

    @NotNull(message = "La forma de pago es requerida")
    private FormaPago formaPago;

    private Integer plazoDias;
    private String descripcionPago;
    private String observaciones;

    @Data
    public static class ProveedorDto {
        private UUID tempId; // Para mapear items en el frontend antes de persistir
        @NotBlank(message = "Nombre de proveedor requerido")
        private String nombre;
        @NotBlank(message = "NIT de proveedor requerido")
        private String nit;
        @Email(message = "Email inválido")
        private String email;
        private String telefono;
    }

    @Data
    public static class ItemDto {
        @NotBlank(message = "Nombre del producto requerido")
        private String nombreProducto;
        @Min(value = 1, message = "La cantidad mínima es 1")
        private int cantidad;
        @NotBlank(message = "La unidad es requerida")
        private String unidad;
        @NotNull(message = "El valor unitario es requerido")
        @DecimalMin(value = "0.01", message = "El valor unitario debe ser mayor a 0")
        private BigDecimal valorUnitario;
        @NotNull(message = "El proveedor es requerido para el ítem")
        private String proveedorNit; // Usaremos NIT o un ID temporal para vincular
    }
}
