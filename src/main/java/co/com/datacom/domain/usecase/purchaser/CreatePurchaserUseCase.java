package co.com.datacom.domain.usecase.purchaser;

import co.com.datacom.domain.models.purchaser.Purchaser;
import co.com.datacom.domain.models.purchaser.gateway.PurchaserRepository;

import java.util.UUID;

public class CreatePurchaserUseCase {
    private final PurchaserRepository repository;

    public CreatePurchaserUseCase(PurchaserRepository repository) {
        this.repository = repository;
    }

    public Purchaser execute(Purchaser purchaser) {
        if (purchaser == null) {
            throw new IllegalArgumentException("El comprador no puede ser nulo");
        }
        if (purchaser.getComprador() == null || purchaser.getComprador().isBlank()) {
            throw new IllegalArgumentException("El nombre del comprador es requerido");
        }

        Purchaser toSave = purchaser.getId() == null || purchaser.getId().isBlank()
                ? purchaser.toBuilder().id(UUID.randomUUID().toString()).build()
                : purchaser;

        return repository.save(toSave);
    }
}
