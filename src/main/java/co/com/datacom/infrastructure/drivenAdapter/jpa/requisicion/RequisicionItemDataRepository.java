package co.com.datacom.infrastructure.drivenAdapter.jpa.requisicion;

import co.com.datacom.infrastructure.drivenAdapter.jpa.requisicion.data.RequisicionItemData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RequisicionItemDataRepository extends JpaRepository<RequisicionItemData, String> {
}
