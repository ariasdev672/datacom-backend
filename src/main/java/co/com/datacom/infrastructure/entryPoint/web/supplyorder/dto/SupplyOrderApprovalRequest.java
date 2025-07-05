package co.com.datacom.infrastructure.entryPoint.web.supplyorder.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder(toBuilder = true)
@AllArgsConstructor
@NoArgsConstructor
public class SupplyOrderApprovalRequest {
    @NotBlank(message = "El ID del aprobador es requerido")
    private String approverId;
} 