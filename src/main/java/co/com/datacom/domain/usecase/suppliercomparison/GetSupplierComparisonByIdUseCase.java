package co.com.datacom.domain.usecase.suppliercomparison;

import co.com.datacom.domain.models.suppliercomparison.gateway.SupplierComparisonRepository;
import lombok.RequiredArgsConstructor;

import java.util.Map;
import java.util.NoSuchElementException;

@RequiredArgsConstructor
public class GetSupplierComparisonByIdUseCase {
    private final SupplierComparisonRepository repository;

    public Map<String, Object> execute(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("id is required");
        }
        return repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Comparación no encontrada: " + id));
    }
}
