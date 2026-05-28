package co.com.datacom.infrastructure.drivenAdapter.jpa.costcenter;

import co.com.datacom.domain.models.costcenter.CostCenter;
import co.com.datacom.domain.models.costcenter.CostCenterState;
import co.com.datacom.domain.models.costcenter.gateway.CostCenterRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class CostCenterRepositoryAdapter implements CostCenterRepository {

    private final CostCenterJpaRepository jpaRepository;

    @Override
    public CostCenter save(CostCenter costCenter) {
        return jpaRepository.save(costCenter);
    }

    @Override
    public Optional<CostCenter> findById(String id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<CostCenter> findAll(CostCenterState state, String query) {
        String stateStr = state != null ? state.name() : null;
        return jpaRepository.findAllByFilters(stateStr, query);
    }

    @Override
    public void deleteById(String id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public boolean existsByCode(String code) {
        if (code == null || code.isBlank()) {
            return false;
        }
        return jpaRepository.existsByCode(code);
    }
}
