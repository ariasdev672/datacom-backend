package co.com.datacom.domain.usecase.supplier;

import co.com.datacom.domain.models.supplier.Supplier;
import co.com.datacom.domain.models.supplier.gateway.SupplierRepository;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@RequiredArgsConstructor
public class CreateSupplierUseCase {
    private final SupplierRepository repository;

    public Supplier execute(Supplier supplier) {
        if (supplier == null)
            throw new IllegalArgumentException("supplier is required");
        if (supplier.getNit() == null || supplier.getNit().isBlank()) {
            throw new IllegalArgumentException("NIT is required");
        }
        // ensure id
        Supplier toSave = supplier.getId() == null || supplier.getId().isBlank()
                ? supplier.toBuilder().id(UUID.randomUUID().toString()).build()
                : supplier;
        return repository.save(toSave);
    }
}
