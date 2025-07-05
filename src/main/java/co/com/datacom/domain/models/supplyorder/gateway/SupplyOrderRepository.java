package co.com.datacom.domain.models.supplyorder.gateway;

import co.com.datacom.domain.models.supplyorder.SupplyOrder;

import java.util.List;

public interface SupplyOrderRepository {
    void createSupplyOrder(SupplyOrder supplyOrder);
    List<SupplyOrder> findByOwnerUserId(String ownerUserId);
    List<SupplyOrder> findByApproverUserId(String approverUserId);
}
