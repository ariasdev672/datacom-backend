package co.com.datacom.cotizacion.application.dto;

import lombok.Builder;
import lombok.Data;
import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Data
@Builder
public class ComparativoDto {
    private List<String> productos;
    private List<ProveedorInfo> proveedores;
    private List<ProductoMatriz> matriz;

    @Data
    @Builder
    public static class ProveedorInfo {
        private UUID id;
        private String nombre;
    }

    @Data
    @Builder
    public static class ProductoMatriz {
        private String producto;
        private List<PrecioProveedorDto> precios;
    }

    @Data
    @Builder
    public static class PrecioProveedorDto {
        private UUID proveedorId;
        private BigDecimal valorUnitario;
        private BigDecimal valorTotal;
        private boolean esMenor;
        private boolean esMayor;
    }
}
