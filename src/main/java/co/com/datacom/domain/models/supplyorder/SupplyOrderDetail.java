package co.com.datacom.domain.models.supplyorder;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder(toBuilder = true)
public class SupplyOrderDetail {
    private final String id;
    private final String productName;
    private final int quantity;
    private final String unit;
    private final BigDecimal unitPrice;

    public BigDecimal total() {
        if (unitPrice == null) {
            return BigDecimal.ZERO;
        }
        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }
}
