package co.com.datacom.domain.models.supplyorder;

import lombok.Builder;
import lombok.Data;

import java.util.Calendar;

@Data
@Builder(toBuilder = true)
public class ShippingAddress {
    private final String address;
    private final String contact;
    private final String cellphone;
    private final Calendar deliveryDate;
    private final String ciudad;
    private final String departamento;
    private final String departamentoId;
    private final String departamentoNombre;
    private final String areaNombre;
}
