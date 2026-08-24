package co.com.datacom.domain.usecase.purchaseservice;

import co.com.datacom.domain.models.purchaseservice.gateway.PurchaseServiceRepository;

public class DeletePurchaseServiceUseCase {
    private final PurchaseServiceRepository repository;

    public DeletePurchaseServiceUseCase(PurchaseServiceRepository repository) {
        this.repository = repository;
    }

    public void execute(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("El ID es requerido para eliminar la orden de compra-servicio");
        }
        repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Orden de compra-servicio no encontrada con ID: " + id));
        repository.deleteById(id);
    }
}
