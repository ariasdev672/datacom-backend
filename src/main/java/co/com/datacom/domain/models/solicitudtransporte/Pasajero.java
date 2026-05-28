package co.com.datacom.domain.models.solicitudtransporte;

import lombok.*;
import java.util.UUID;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Pasajero {
    private UUID idPasajero;
    private int numeroPasajero;
    private String nombre;
    private String documento;
    private LocalDate fechaNacimiento;
    private String cargo;
    private String contacto;
}
