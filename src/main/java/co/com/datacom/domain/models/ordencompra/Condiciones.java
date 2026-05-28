package co.com.datacom.domain.models.ordencompra;

import co.com.datacom.domain.models.ordencompra.enums.FormaPago;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Condiciones {
    private FormaPago formaPago;
    private Integer plazoPago;
    private String garantias;
    private String lugarEntrega;
    private LocalDate fechaEntrega;
    private String observaciones;
    private String responsableRecepcion;
    private String contacto;
    private String celular;
}
