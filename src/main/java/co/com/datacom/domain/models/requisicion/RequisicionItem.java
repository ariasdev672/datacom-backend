package co.com.datacom.domain.models.requisicion;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RequisicionItem {
    private String id;
    private int numeroItem;
    private String detalle;
    private String unidad;
    private int cantidad;
    private BigDecimal precioUnitario;
    private BigDecimal totalItem;         // Calculado: cantidad * precioUnitario
}
