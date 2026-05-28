package co.com.datacom.domain.models.ordencompra;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Proveedor {
    private String nombre;
    private String nit;
    private String direccion;
    private String telefono;
    private String email;
}
