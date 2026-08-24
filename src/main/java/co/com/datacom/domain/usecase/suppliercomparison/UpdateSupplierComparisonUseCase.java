package co.com.datacom.domain.usecase.suppliercomparison;

import co.com.datacom.domain.models.suppliercomparison.gateway.SupplierComparisonRepository;
import lombok.RequiredArgsConstructor;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;

@RequiredArgsConstructor
public class UpdateSupplierComparisonUseCase {
    private final SupplierComparisonRepository repository;

    public Map<String, Object> execute(String id, Map<String, Object> payload) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("id is required");
        }
        if (payload == null) {
            throw new IllegalArgumentException("payload is required");
        }

        Map<String, Object> existing = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Comparación no encontrada: " + id));

        Map<String, Object> merged = new LinkedHashMap<>(existing);
        merged.putAll(payload);
        merged.put("id", id);
        merged.put("updatedAt", Instant.now().toString());
        return repository.save(merged);
    }
}
