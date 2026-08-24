package co.com.datacom.domain.models.purchaser;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder(toBuilder = true)
@AllArgsConstructor
@NoArgsConstructor
public class Purchaser {
    private String id;
    private String comprador;
    private String nit;
    private String ciudad;
    private String despacho;
    private String direccion;
}
