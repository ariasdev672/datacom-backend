package co.com.datacom.domain.usecase.purchaser;

import co.com.datacom.domain.models.purchaser.Purchaser;
import co.com.datacom.domain.models.purchaser.gateway.PurchaserRepository;

public class UpdatePurchaserUseCase {
    private final PurchaserRepository repository;

    public UpdatePurchaserUseCase(PurchaserRepository repository) {
        this.repository = repository;
    }

    public Purchaser execute(Purchaser purchaser) {
        if (purchaser == null || purchaser.getId() == null || purchaser.getId().isBlank()) {
            throw new IllegalArgumentException("El ID del comprador es requerido para actualizar");
        }
        return repository.save(purchaser);
    }
}
