package co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder;

import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.data.SupplyPlans;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SupplyPlansDataRepository extends JpaRepository<SupplyPlans, String> {
}
