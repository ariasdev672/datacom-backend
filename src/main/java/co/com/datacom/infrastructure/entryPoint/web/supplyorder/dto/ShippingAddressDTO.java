package co.com.datacom.infrastructure.entryPoint.web.supplyorder.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Calendar;

@Data
@Builder(toBuilder = true)
@AllArgsConstructor
@NoArgsConstructor
public class ShippingAddressDTO {
    private String contact;
    private String cellphone;
    private Calendar deliveryDate;
    private String address;
    private String departamento;
    private String ciudad;
    private String departamentoId;
    private String departamentoNombre;
    private String areaNombre;
}
