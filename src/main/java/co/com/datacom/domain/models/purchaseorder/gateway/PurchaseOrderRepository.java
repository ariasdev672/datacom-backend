package co.com.datacom.domain.models.purchaseorder.gateway;

import co.com.datacom.domain.models.purchaseorder.PurchaseOrder;
import co.com.datacom.domain.models.purchaseorder.PurchaseOrderStatus;

public interface PurchaseOrderRepository {
    void createPurchaseOrder(PurchaseOrder purchaseOrder);

    java.util.List<PurchaseOrder> findAll();

    java.util.Optional<PurchaseOrder> findById(String id);

    void updateStatus(String id, PurchaseOrderStatus newStatus);

    void update(PurchaseOrder purchaseOrder);
}
