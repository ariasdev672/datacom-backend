package co.com.datacom.domain.models.supplyrequest;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
public class SupplyRequestApprover {
    private String id;
    private String requestId; // Para vincular al padre si se requiere
    
    private String usuario;
    private String rol;
    private String email;
}
