package co.com.datacom.domain.usecase.purchaser;

import co.com.datacom.domain.models.purchaser.Purchaser;
import co.com.datacom.domain.models.purchaser.gateway.PurchaserRepository;

public class GetPurchaserByIdUseCase {
    private final PurchaserRepository repository;

    public GetPurchaserByIdUseCase(PurchaserRepository repository) {
        this.repository = repository;
    }

    public Purchaser execute(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Comprador no encontrado con ID: " + id));
    }
}
