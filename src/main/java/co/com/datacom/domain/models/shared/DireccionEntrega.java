package co.com.datacom.domain.models.shared;

import lombok.Builder;
import lombok.Data;

@Data
@Builder(toBuilder = true)
public class DireccionEntrega {
    private final String id;
    private final String contacto;
    private final String telefono;
    private final String fechaEntrega;
    private final String direccion;
    private final String ciudad;
    private final boolean requiereFlete;
}
