package co.com.datacom.infrastructure.drivenAdapter.jpa.supplyrequest;

import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyrequest.data.SupplyRequestHistoryData;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SupplyRequestHistoryDataRepository extends JpaRepository<SupplyRequestHistoryData, String> {
}
