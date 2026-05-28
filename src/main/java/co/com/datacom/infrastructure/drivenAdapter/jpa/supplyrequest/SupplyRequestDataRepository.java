package co.com.datacom.infrastructure.drivenAdapter.jpa.supplyrequest;

import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyrequest.data.SupplyRequestData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SupplyRequestDataRepository extends JpaRepository<SupplyRequestData, String> {
}
