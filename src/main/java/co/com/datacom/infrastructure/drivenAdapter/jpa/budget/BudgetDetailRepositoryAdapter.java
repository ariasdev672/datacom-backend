package co.com.datacom.infrastructure.drivenAdapter.jpa.budget;

import co.com.datacom.domain.models.budget.BudgetDetail;
import co.com.datacom.domain.models.budget.gateway.BudgetDetailRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class BudgetDetailRepositoryAdapter implements BudgetDetailRepository {

    private final BudgetDetailJpaRepository jpaRepository;

    @Override
    public BudgetDetail save(BudgetDetail detail) {
        return jpaRepository.save(detail);
    }

    @Override
    public Optional<BudgetDetail> findById(String id) {
        return jpaRepository.findById(id);
    }

    @Override
    public Optional<BudgetDetail> findByIdAndBudgetId(String id, String budgetId) {
        return jpaRepository.findByIdAndBudgetId(id, budgetId);
    }

    @Override
    public List<BudgetDetail> findAllByBudgetId(String budgetId) {
        return jpaRepository.findAllByBudgetIdOrderByDetailDateDescCreatedAtDesc(budgetId);
    }

    @Override
    public void deleteById(String id) {
        jpaRepository.deleteById(id);
    }
}
