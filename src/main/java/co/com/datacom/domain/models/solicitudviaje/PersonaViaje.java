package co.com.datacom.domain.models.solicitudviaje;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PersonaViaje {
    private String nombre;
    private String documento;
    private String cargo;
    private String telefono;
}
