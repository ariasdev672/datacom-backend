package co.com.datacom.infrastructure.drivenAdapter.jpa.supportrequest;

import co.com.datacom.infrastructure.drivenAdapter.jpa.supportrequest.data.SupportRequestData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface SupportRequestJpaRepository extends JpaRepository<SupportRequestData, Long> {

    @Query("SELECT s FROM SupportRequestData s " +
           "WHERE (:status IS NULL OR s.status = :status) " +
           "AND (:email IS NULL OR s.email = :email) " +
           "ORDER BY s.createdAt DESC")
    List<SupportRequestData> findAllByFilters(
            @Param("status") String status,
            @Param("email") String email);
}
