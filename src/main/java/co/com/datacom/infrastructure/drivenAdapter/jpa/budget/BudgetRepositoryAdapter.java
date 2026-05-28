package co.com.datacom.infrastructure.drivenAdapter.jpa.budget;

import co.com.datacom.domain.models.budget.Budget;
import co.com.datacom.domain.models.budget.gateway.BudgetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class BudgetRepositoryAdapter implements BudgetRepository {

    private final BudgetJpaRepository jpaRepository;

    @Override
    public Budget save(Budget budget) {
        return jpaRepository.save(budget);
    }

    @Override
    public Optional<Budget> findById(String id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<Budget> findAll(Integer fiscalYear, String query) {
        return jpaRepository.findAllByFilters(fiscalYear, query);
    }

    @Override
    public void deleteById(String id) {
        jpaRepository.deleteById(id);
    }
}
