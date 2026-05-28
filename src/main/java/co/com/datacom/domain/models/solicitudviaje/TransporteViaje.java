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
public class TransporteViaje {
    private String origen;
    private String destino;
    private LocalDate fechaSalida;
    private LocalDate fechaRegreso;
    private String tipoTransporte; // TERRESTRE, AEREO, etc.
    private Integer numeroPersonas;
}
