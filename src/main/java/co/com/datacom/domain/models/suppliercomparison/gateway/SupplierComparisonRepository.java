package co.com.datacom.domain.models.suppliercomparison.gateway;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface SupplierComparisonRepository {
    Map<String, Object> save(Map<String, Object> comparison);

    Optional<Map<String, Object>> findById(String id);

    List<Map<String, Object>> findAll();

    void deleteById(String id);
}
