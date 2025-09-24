package co.com.datacom.domain.usecase.supplier;

import co.com.datacom.domain.models.supplier.gateway.SupplierRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class DeleteSupplierUseCase {
    private final SupplierRepository repository;

    public void execute(String id) {
        if (id == null || id.isBlank())
            throw new IllegalArgumentException("id is required");
        repository.deleteById(id);
    }
}
