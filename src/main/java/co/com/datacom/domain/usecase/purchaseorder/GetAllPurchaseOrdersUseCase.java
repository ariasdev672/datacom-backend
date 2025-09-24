package co.com.datacom.domain.usecase.purchaseorder;

import co.com.datacom.domain.models.purchaseorder.PurchaseOrder;
import co.com.datacom.domain.models.purchaseorder.gateway.PurchaseOrderRepository;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class GetAllPurchaseOrdersUseCase {
    private final PurchaseOrderRepository repository;

    public List<PurchaseOrder> execute() {
        return repository.findAll();
    }
}

