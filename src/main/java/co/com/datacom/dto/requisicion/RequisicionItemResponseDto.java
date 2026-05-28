package co.com.datacom.dto.requisicion;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RequisicionItemResponseDto {
    private String idItem;
    private int numeroItem;
    private String detalle;
    private String unidad;
    private int cantidad;
    private BigDecimal precioUnitario;
    private BigDecimal totalItem;
}
