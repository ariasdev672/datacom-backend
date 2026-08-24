package co.com.datacom.domain.models.supplyrequest;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
public class SupplyRequestProduct {
    private String id;
    private String projectId; // Para vincular al padre si se requiere
    
    private String descripcion;
    private Double cantidad;
    private String unidadMedida;
    private BigDecimal valorUnitario;
    
    // Campos para suscripciones
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
}
