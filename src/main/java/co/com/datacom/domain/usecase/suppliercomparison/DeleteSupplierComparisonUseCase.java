package co.com.datacom.domain.usecase.suppliercomparison;

import co.com.datacom.domain.models.suppliercomparison.gateway.SupplierComparisonRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class DeleteSupplierComparisonUseCase {
    private final SupplierComparisonRepository repository;

    public void execute(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("id is required");
        }
        repository.deleteById(id);
    }
}
