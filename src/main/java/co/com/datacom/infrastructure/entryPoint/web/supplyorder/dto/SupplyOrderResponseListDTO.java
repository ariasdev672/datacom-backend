package co.com.datacom.infrastructure.entryPoint.web.supplyorder.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Calendar;
import java.util.List;

@Data
@Builder(toBuilder = true)
@AllArgsConstructor
@NoArgsConstructor
public class SupplyOrderResponseListDTO {
    private String id;
    private String code;
    private String subdireccion;
    private String description;
    private String ownerUserId;
    private String status;
    private String supplyUserId;
    private String statusDescription;
    private Calendar deliveryDate;
    private BigDecimal amount;
}
