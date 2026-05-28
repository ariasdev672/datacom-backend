package co.com.datacom.infrastructure.drivenAdapter.jpa.budget;

import co.com.datacom.domain.models.budget.Budget;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface BudgetJpaRepository extends JpaRepository<Budget, String> {

    @Query("SELECT b FROM Budget b WHERE " +
           "(:fiscalYear IS NULL OR b.fiscalYear = :fiscalYear) AND " +
           "(:query IS NULL OR LOWER(b.name) LIKE LOWER(CONCAT('%', :query, '%')) OR LOWER(b.responsibleArea) LIKE LOWER(CONCAT('%', :query, '%')))")
    List<Budget> findAllByFilters(@Param("fiscalYear") Integer fiscalYear, @Param("query") String query);
}
