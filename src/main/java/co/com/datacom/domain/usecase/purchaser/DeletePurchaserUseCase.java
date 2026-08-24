package co.com.datacom.domain.usecase.purchaser;

import co.com.datacom.domain.models.purchaser.gateway.PurchaserRepository;

public class DeletePurchaserUseCase {
    private final PurchaserRepository repository;

    public DeletePurchaserUseCase(PurchaserRepository repository) {
        this.repository = repository;
    }

    public void execute(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("El ID del comprador es requerido para eliminar");
        }
        repository.deleteById(id);
    }
}
