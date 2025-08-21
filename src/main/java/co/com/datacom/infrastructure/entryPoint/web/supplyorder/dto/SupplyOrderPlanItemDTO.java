package co.com.datacom.infrastructure.entryPoint.web.supplyorder.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SupplyOrderPlanItemDTO {
    private String id;
    private String supplyOrderId;
    private String planItemId;
    private double percentage;
    private BigDecimal allocatedAmount;
    private String planItemDescription;
}