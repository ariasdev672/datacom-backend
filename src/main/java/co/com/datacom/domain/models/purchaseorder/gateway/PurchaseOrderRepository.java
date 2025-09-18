package co.com.datacom.domain.models.purchaseorder.gateway;

import co.com.datacom.domain.models.purchaseorder.PurchaseOrder;

public interface PurchaseOrderRepository {
    void createPurchaseOrder(PurchaseOrder purchaseOrder);
}
