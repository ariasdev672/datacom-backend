package co.com.datacom.domain.models.terceros;

import lombok.Builder;
import lombok.Data;

@Data
@Builder(toBuilder = true)
public class TerceroDomain {
    private final String id;
    private final String identificacion;
    private final String nombre;
    private final String primerApellido;
    private final String segundoApellido;
    private final String direccion;
    private final String telefono;
    private final String email;
}
