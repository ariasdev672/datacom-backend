package co.com.datacom.domain.models.ordencompra;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrdenItem {
    private String idItem;
    private int numeroItem;
    private String descripcion;
    private String unidad;
    private int cantidad;
    private BigDecimal valorUnitario;
    
    // Total calculado
    private BigDecimal valorTotal;
}
