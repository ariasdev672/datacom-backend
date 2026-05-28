package co.com.datacom.repository.permissions;

import co.com.datacom.entity.permissions.WorkerPermission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public interface WorkerPermissionRepository extends JpaRepository<WorkerPermission, Long> {

    @Modifying
    @Transactional
    @Query("DELETE FROM WorkerPermission wp WHERE wp.worker.id = :workerId")
    void deleteAllByWorkerId(@Param("workerId") Long workerId);

    @Query("SELECT wp.action.id FROM WorkerPermission wp WHERE wp.worker.id = :workerId")
    List<Long> findGrantedActionIdsByWorkerId(@Param("workerId") Long workerId);

    long countByWorker_Id(Long workerId);
}
