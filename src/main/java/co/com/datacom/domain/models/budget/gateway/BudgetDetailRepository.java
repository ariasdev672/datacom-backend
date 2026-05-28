package co.com.datacom.domain.models.budget.gateway;

import co.com.datacom.domain.models.budget.BudgetDetail;

import java.util.List;
import java.util.Optional;

public interface BudgetDetailRepository {
    BudgetDetail save(BudgetDetail detail);
    Optional<BudgetDetail> findById(String id);
    Optional<BudgetDetail> findByIdAndBudgetId(String id, String budgetId);
    List<BudgetDetail> findAllByBudgetId(String budgetId);
    void deleteById(String id);
}
