package co.com.datacom.domain.usecase.suppliercomparison;

import co.com.datacom.domain.models.suppliercomparison.gateway.SupplierComparisonRepository;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Map;

@RequiredArgsConstructor
public class GetAllSupplierComparisonsUseCase {
    private final SupplierComparisonRepository repository;

    public List<Map<String, Object>> execute() {
        return repository.findAll();
    }
}
