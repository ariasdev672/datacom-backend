package co.com.datacom.repository.permissions;

import co.com.datacom.entity.permissions.Worker;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WorkerRepository extends JpaRepository<Worker, Long> {

    List<Worker> findByFullNameContainingIgnoreCaseAndActiveTrue(String name);

    @Query("SELECT w FROM Worker w " +
            "WHERE w.active = true " +
            "AND (LOWER(w.fullName) LIKE LOWER(CONCAT('%', :term, '%')) " +
            "  OR LOWER(w.code) LIKE LOWER(CONCAT('%', :term, '%'))) " +
            "ORDER BY w.fullName ASC")
    List<Worker> searchByNameOrCode(@Param("term") String term);
}
