package co.com.datacom.infrastructure.drivenAdapter.jpa.suppliercomparison;

import co.com.datacom.infrastructure.drivenAdapter.jpa.suppliercomparison.data.SupplierComparisonData;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SupplierComparisonDataRepository extends JpaRepository<SupplierComparisonData, String> {
}
