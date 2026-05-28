package co.com.datacom.domain.models.budget.gateway;

import co.com.datacom.domain.models.budget.Budget;

import java.util.List;
import java.util.Optional;

public interface BudgetRepository {
    Budget save(Budget budget);
    Optional<Budget> findById(String id);
    List<Budget> findAll(Integer fiscalYear, String query);
    void deleteById(String id);
}
