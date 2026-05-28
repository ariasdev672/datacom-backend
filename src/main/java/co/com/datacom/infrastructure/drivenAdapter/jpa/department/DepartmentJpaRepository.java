package co.com.datacom.infrastructure.drivenAdapter.jpa.department;

import co.com.datacom.domain.models.department.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface DepartmentJpaRepository extends JpaRepository<Department, Long> {
    
    @Query("SELECT d FROM Department d WHERE " +
           "(:status IS NULL OR d.status = :status) AND " +
           "(:query IS NULL OR LOWER(d.name) LIKE LOWER(CONCAT('%', :query, '%')) OR LOWER(d.code) LIKE LOWER(CONCAT('%', :query, '%')))")
    List<Department> findAllByFilters(@Param("status") String status, @Param("query") String query);

    boolean existsByCode(String code);
}
