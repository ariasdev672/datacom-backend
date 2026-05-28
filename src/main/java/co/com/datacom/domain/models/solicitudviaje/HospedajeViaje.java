package co.com.datacom.domain.models.solicitudviaje;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HospedajeViaje {
    private String ciudad;
    private String hotel;
    private LocalDate fechaIngreso;
    private LocalDate fechaSalida;
    private Integer numeroHabitaciones;
    private Integer numeroPersonas;
}
