package co.com.datacom.infrastructure.entryPoint.web.purchaser.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder(toBuilder = true)
@AllArgsConstructor
@NoArgsConstructor
public class PurchaserResponse {
    private String id;
    private String comprador;
    private String nit;
    private String ciudad;
    private String despacho;
    private String direccion;
}
