package co.com.datacom.infrastructure.drivenAdapter.jpa.costcenter;

import co.com.datacom.domain.models.costcenter.CostCenter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CostCenterJpaRepository extends JpaRepository<CostCenter, String> {

    @Query("SELECT c FROM CostCenter c WHERE " +
           "(:state IS NULL OR c.state = :state) AND " +
           "(:query IS NULL OR LOWER(c.name) LIKE LOWER(CONCAT('%', :query, '%')) OR LOWER(c.code) LIKE LOWER(CONCAT('%', :query, '%')))")
    List<CostCenter> findAllByFilters(@Param("state") String state, @Param("query") String query);

    boolean existsByCode(String code);
}
