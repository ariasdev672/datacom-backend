package co.com.datacom.domain.models.supplyrequest;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
public class SupplyRequestProject {
    private String id;
    private String requestId; // Para vincular al padre si se requiere
    
    private String planAbastecimientoId;
    private String planAbastecimiento;
    private String itemId;
    private String item;
    private Double porcentaje;
    private Double presupuestoDisponibleRubro;
    private Double presupuestoAsignado;
    
    // Jerarquía anidada
    private List<SupplyRequestProduct> productosServicios;
}
