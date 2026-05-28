package co.com.datacom.infrastructure.drivenAdapter.jpa.solicitudviaje.data;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Getter
@Setter
@Embeddable
public class TransporteViajeData {
    private String origen;
    private String destino;
    private LocalDate fechaSalida;
    private LocalDate fechaRegreso;
    private String tipoTransporte;
    private Integer numeroPersonas;
}
