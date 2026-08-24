package co.com.datacom.domain.usecase.suppliercomparison;

import co.com.datacom.domain.models.suppliercomparison.gateway.SupplierComparisonRepository;
import lombok.RequiredArgsConstructor;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;

@RequiredArgsConstructor
public class CreateSupplierComparisonUseCase {
    private final SupplierComparisonRepository repository;

    public Map<String, Object> execute(Map<String, Object> payload) {
        if (payload == null) {
            throw new IllegalArgumentException("payload is required");
        }

        Map<String, Object> record = new LinkedHashMap<>(payload);
        String timestamp = Instant.now().toString();
        record.putIfAbsent("id", "cmp-" + UUID.randomUUID());
        record.putIfAbsent("createdAt", timestamp);
        record.put("updatedAt", timestamp);
        return repository.save(record);
    }
}
