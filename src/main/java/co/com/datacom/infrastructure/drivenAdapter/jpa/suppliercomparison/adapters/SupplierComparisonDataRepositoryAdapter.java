package co.com.datacom.infrastructure.drivenAdapter.jpa.suppliercomparison.adapters;

import co.com.datacom.domain.models.suppliercomparison.gateway.SupplierComparisonRepository;
import co.com.datacom.infrastructure.drivenAdapter.jpa.suppliercomparison.SupplierComparisonDataRepository;
import co.com.datacom.infrastructure.drivenAdapter.jpa.suppliercomparison.mappers.SupplierComparisonDataMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class SupplierComparisonDataRepositoryAdapter implements SupplierComparisonRepository {

    private final SupplierComparisonDataRepository repository;

    @Override
    public Map<String, Object> save(Map<String, Object> comparison) {
        var data = SupplierComparisonDataMapper.toData(comparison);
        var saved = repository.save(data);
        return SupplierComparisonDataMapper.toDomain(saved);
    }

    @Override
    public Optional<Map<String, Object>> findById(String id) {
        return repository.findById(id).map(SupplierComparisonDataMapper::toDomain);
    }

    @Override
    public List<Map<String, Object>> findAll() {
        return repository.findAll().stream()
                .map(SupplierComparisonDataMapper::toDomain)
                .sorted(Comparator.comparing(
                        item -> asSortableDate(item.get("updatedAt"), item.get("createdAt")),
                        Comparator.reverseOrder()))
                .toList();
    }

    @Override
    public void deleteById(String id) {
        repository.deleteById(id);
    }

    private static String asSortableDate(Object updatedAt, Object createdAt) {
        if (updatedAt != null && !String.valueOf(updatedAt).isBlank()) {
            return String.valueOf(updatedAt);
        }
        if (createdAt != null && !String.valueOf(createdAt).isBlank()) {
            return String.valueOf(createdAt);
        }
        return "";
    }
}
