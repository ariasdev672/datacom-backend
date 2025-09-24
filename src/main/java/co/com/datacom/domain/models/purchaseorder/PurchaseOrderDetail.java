package co.com.datacom.domain.models.purchaseorder;

import co.com.datacom.domain.models.shared.SupplierInfo;
import co.com.datacom.domain.models.supplyorder.SupplyOrder;
import lombok.Builder;
import lombok.Data;

@Data
@Builder(toBuilder = true)
public class PurchaseOrderDetail {
    private final PurchaseOrder purchaseOrder;
    private final SupplyOrder supplyOrder;
    private final SupplierInfo supplier;
}


