package co.com.datacom.domain.models.supplyorder;

import co.com.datacom.domain.models.shared.StringUtil;
import co.com.datacom.domain.models.shared.exceptions.BusinessException;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class SupplyOrderFactory {
    public static SupplyOrder create(SupplyOrder supplyOrder) {
        if (checkRequiredField(supplyOrder)) {
            throw BusinessException.Type.INVALID_SOLICITUD_INITIAL_DATA.build();
        }
        return supplyOrder;
    }

    public static SupplyOrder update(SupplyOrder supplyOrder) {
        if (checkRequiredField(supplyOrder)) {
            throw BusinessException.Type.INVALID_SOLICITUD_INITIAL_DATA.build();
        }
        return supplyOrder;
    }

    protected static boolean checkRequiredField(SupplyOrder supplyOrder) {
        return StringUtil.isEmpty(
                supplyOrder.getId(),
                supplyOrder.getDescription(),
                supplyOrder.getOwnerUserId())
                || supplyOrder.getApprovers() == null
                || supplyOrder.getDetails() == null
                || supplyOrder.getPlanItems() == null
                || supplyOrder.getShippingAddress() == null;
    }

}
