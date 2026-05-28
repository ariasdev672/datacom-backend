package co.com.datacom.domain.models.supplyrequest;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SupplyRequestHistory {
    private String id;
    private String requestId;
    private String estado;
    private String nota;
    private LocalDateTime fecha;
}
