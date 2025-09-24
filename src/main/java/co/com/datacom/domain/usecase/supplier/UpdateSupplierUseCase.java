package co.com.datacom.domain.usecase.supplier;

import co.com.datacom.domain.models.supplier.Supplier;
import co.com.datacom.domain.models.supplier.gateway.SupplierRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class UpdateSupplierUseCase {
    private final SupplierRepository repository;

    public Supplier execute(Supplier supplier) {
        if (supplier == null || supplier.getId() == null || supplier.getId().isBlank()) {
            throw new IllegalArgumentException("supplier id is required");
        }
        return repository.save(supplier);
    }
}
