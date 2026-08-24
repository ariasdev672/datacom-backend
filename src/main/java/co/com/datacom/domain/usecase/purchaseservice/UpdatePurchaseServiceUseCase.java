package co.com.datacom.domain.usecase.purchaseservice;

import co.com.datacom.domain.models.purchaseservice.PurchaseService;
import co.com.datacom.domain.models.purchaseservice.gateway.PurchaseServiceRepository;

import java.util.Date;

public class UpdatePurchaseServiceUseCase {
    private final PurchaseServiceRepository repository;

    public UpdatePurchaseServiceUseCase(PurchaseServiceRepository repository) {
        this.repository = repository;
    }

    public PurchaseService execute(PurchaseService purchaseService) {
        if (purchaseService == null || purchaseService.getId() == null || purchaseService.getId().isBlank()) {
            throw new IllegalArgumentException("El ID es requerido para actualizar la orden de compra-servicio");
        }
        PurchaseService current = repository.findById(purchaseService.getId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Orden de compra-servicio no encontrada con ID: " + purchaseService.getId()));

        PurchaseService merged = current.toBuilder()
                .purchaserIds(purchaseService.getPurchaserIds() != null
                        ? purchaseService.getPurchaserIds() : current.getPurchaserIds())
                .supplierIds(purchaseService.getSupplierIds() != null
                        ? purchaseService.getSupplierIds() : current.getSupplierIds())
                .products(purchaseService.getProducts() != null
                        ? purchaseService.getProducts() : current.getProducts())
                .updatedAt(new Date())
                .build();

        return repository.save(merged);
    }
}
