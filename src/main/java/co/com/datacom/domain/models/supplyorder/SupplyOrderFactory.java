package co.com.datacom.domain.models.supplyorder;

import co.com.datacom.domain.models.shared.StringUtil;
import co.com.datacom.domain.models.shared.exceptions.BusinessException;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class SupplyOrderFactory {
    private static final Logger logger = LoggerFactory.getLogger(SupplyOrderFactory.class);

    public static SupplyOrder create(SupplyOrder supplyOrder) {
        if (supplyOrder == null) {
            throw new NullPointerException("supplyOrder cannot be null");
        }
        if (checkRequiredField(supplyOrder)) {
            logger.warn("Invalid solicitud initial data.");
            throw BusinessException.Type.INVALID_SOLICITUD_INITIAL_DATA.build();
        }
        return supplyOrder;
    }

    public static SupplyOrder update(SupplyOrder supplyOrder) {
        if (supplyOrder == null) {
            throw new NullPointerException("supplyOrder cannot be null");
        }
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
