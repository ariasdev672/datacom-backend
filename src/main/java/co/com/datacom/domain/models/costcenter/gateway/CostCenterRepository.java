package co.com.datacom.domain.models.costcenter.gateway;

import co.com.datacom.domain.models.costcenter.CostCenter;
import co.com.datacom.domain.models.costcenter.CostCenterState;

import java.util.List;
import java.util.Optional;

public interface CostCenterRepository {
    CostCenter save(CostCenter costCenter);
    Optional<CostCenter> findById(String id);
    List<CostCenter> findAll(CostCenterState state, String query);
    void deleteById(String id);
    boolean existsByCode(String code);
}
