package co.com.datacom.infrastructure.entryPoint.web.purchaser.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder(toBuilder = true)
@AllArgsConstructor
@NoArgsConstructor
public class PurchaserRequest {
    private String id;

    @NotBlank(message = "El nombre del comprador es requerido")
    private String comprador;

    private String nit;
    private String ciudad;
    private String despacho;
    private String direccion;
}
