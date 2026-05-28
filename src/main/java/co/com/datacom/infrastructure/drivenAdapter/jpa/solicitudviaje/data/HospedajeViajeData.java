package co.com.datacom.infrastructure.drivenAdapter.jpa.solicitudviaje.data;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Getter
@Setter
@Embeddable
public class HospedajeViajeData {
    private String ciudad;
    private String hotel;
    private LocalDate fechaIngresoHospedaje;
    private LocalDate fechaSalidaHospedaje;
    private Integer numeroHabitaciones;
    private Integer numeroPersonasHospedaje;
}
