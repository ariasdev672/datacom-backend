package co.com.datacom.infrastructure.entryPoint.web.supplyrequest.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderNameUpdateRequest {
    @NotBlank
    private String nombreOrden;
}
