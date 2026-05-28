package co.com.datacom.infrastructure.drivenAdapter.jpa.requisicion;

import co.com.datacom.infrastructure.drivenAdapter.jpa.requisicion.data.RequisicionData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RequisicionDataRepository extends JpaRepository<RequisicionData, String> {
    List<RequisicionData> findAllByStatus(String status);
}
