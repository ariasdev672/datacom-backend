package co.com.datacom.infrastructure.drivenAdapter.jpa.budget;

import co.com.datacom.domain.models.budget.BudgetDetail;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BudgetDetailJpaRepository extends JpaRepository<BudgetDetail, String> {

    List<BudgetDetail> findAllByBudgetIdOrderByDetailDateDescCreatedAtDesc(String budgetId);

    Optional<BudgetDetail> findByIdAndBudgetId(String id, String budgetId);
}
