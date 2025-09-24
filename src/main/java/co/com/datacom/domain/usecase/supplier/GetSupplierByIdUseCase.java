package co.com.datacom.domain.usecase.supplier;

import co.com.datacom.domain.models.supplier.Supplier;
import co.com.datacom.domain.models.supplier.gateway.SupplierRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class GetSupplierByIdUseCase {
    private final SupplierRepository repository;

    public Supplier execute(String id) {
        if (id == null || id.isBlank())
            throw new IllegalArgumentException("id is required");
        return repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Supplier not found: " + id));
    }
}
