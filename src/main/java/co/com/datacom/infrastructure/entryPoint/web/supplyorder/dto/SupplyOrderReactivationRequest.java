package co.com.datacom.infrastructure.entryPoint.web.supplyorder.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder(toBuilder = true)
@AllArgsConstructor
@NoArgsConstructor
public class SupplyOrderReactivationRequest {
    @NotBlank(message = "El ID del aprobador es requerido")
    private String approverId;

    @NotBlank(message = "El usuario que reactiva es requerido")
    private String reactivatedByUserId;

    @Size(max = 500, message = "La nota no puede exceder 500 caracteres")
    private String note;
}
