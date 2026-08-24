package co.com.datacom.domain.usecase.purchaseservice;

import co.com.datacom.domain.models.purchaseservice.PurchaseService;
import co.com.datacom.domain.models.purchaseservice.gateway.PurchaseServiceRepository;

public class GetPurchaseServiceByIdUseCase {
    private final PurchaseServiceRepository repository;

    public GetPurchaseServiceByIdUseCase(PurchaseServiceRepository repository) {
        this.repository = repository;
    }

    public PurchaseService execute(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Orden de compra-servicio no encontrada con ID: " + id));
    }
}
