package co.com.datacom.domain.usecase.purchaseservice;

import co.com.datacom.domain.models.purchaseservice.PurchaseService;
import co.com.datacom.domain.models.purchaseservice.gateway.PurchaseServiceRepository;

import java.util.Date;
import java.util.UUID;

public class CreatePurchaseServiceUseCase {
    private final PurchaseServiceRepository repository;

    public CreatePurchaseServiceUseCase(PurchaseServiceRepository repository) {
        this.repository = repository;
    }

    public PurchaseService execute(PurchaseService purchaseService) {
        if (purchaseService == null) {
            throw new IllegalArgumentException("La orden de compra-servicio no puede ser nula");
        }
        if (purchaseService.getPurchaserIds() == null || purchaseService.getPurchaserIds().isEmpty()) {
            throw new IllegalArgumentException("Debe indicar al menos un comprador (id_purchasers)");
        }
        if (purchaseService.getSupplierIds() == null || purchaseService.getSupplierIds().isEmpty()) {
            throw new IllegalArgumentException("Debe indicar al menos un proveedor (id_proveedors)");
        }
        if (purchaseService.getProducts() == null || purchaseService.getProducts().isEmpty()) {
            throw new IllegalArgumentException("Debe indicar al menos un producto");
        }

        PurchaseService toSave = purchaseService.getId() == null || purchaseService.getId().isBlank()
                ? purchaseService.toBuilder().id(UUID.randomUUID().toString()).build()
                : purchaseService;

        toSave = toSave.toBuilder().updatedAt(new Date()).build();

        return repository.save(toSave);
    }
}
