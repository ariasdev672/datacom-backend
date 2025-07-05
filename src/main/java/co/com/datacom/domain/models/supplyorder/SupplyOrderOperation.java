package co.com.datacom.domain.models.supplyorder;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.function.Function;
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class SupplyOrderOperation {

    public static Function<SupplyOrder, BigDecimal> calculateOrderTotal() {
        return supplyOrder -> supplyOrder.getDetails().stream()
                .map(detail -> detail.total())
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
