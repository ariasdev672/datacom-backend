package co.com.datacom.domain.models.supplyorder.gateway;

import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.data.SupplyPlans;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SupplyPlansRepository {
  Optional<SupplyPlans> createSupplyPlan(SupplyPlans plans) throws Exception;

  Optional<SupplyPlans> updateSupplyPlan(String id, SupplyPlans plans) throws Exception;

  Optional<SupplyPlans> getSupplyPlanById(String id);

  Optional<List<SupplyPlans>> getAllSupplyPlans() throws Exception;

  void deleteSupplyPlans(String id) throws Exception;
}
