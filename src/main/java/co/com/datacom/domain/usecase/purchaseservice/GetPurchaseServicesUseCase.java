package co.com.datacom.domain.usecase.purchaseservice;

import co.com.datacom.domain.models.purchaseservice.PurchaseService;
import co.com.datacom.domain.models.purchaseservice.gateway.PurchaseServiceRepository;

import java.util.List;

public class GetPurchaseServicesUseCase {
    private final PurchaseServiceRepository repository;

    public GetPurchaseServicesUseCase(PurchaseServiceRepository repository) {
        this.repository = repository;
    }

    public List<PurchaseService> execute() {
        return repository.findAll();
    }
}
