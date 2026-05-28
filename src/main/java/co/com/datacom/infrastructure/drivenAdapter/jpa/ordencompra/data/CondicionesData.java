package co.com.datacom.infrastructure.drivenAdapter.jpa.ordencompra.data;

import co.com.datacom.domain.models.ordencompra.enums.FormaPago;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;

import java.time.LocalDate;

@Data
@Embeddable
public class CondicionesData {
    private String lugarEntrega;
    private LocalDate fechaEntrega;
    private String responsableRecepcion;

    @Enumerated(EnumType.STRING)
    private FormaPago formaPago;

    @Column(name = "plazo_pago_dias")
    private Integer plazoPago;

    private String garantias;

    @Column(name = "observaciones_condiciones", length = 2000)
    private String observaciones;

    private String contacto;
    private String celular;
}
