package co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder;

import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.data.SupplyOrderData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface SupplyOrderDataRepository extends JpaRepository<SupplyOrderData, String> {
    List<SupplyOrderData> findByOwnerUserId(String ownerUserId);
    
    @Query("SELECT DISTINCT so FROM SupplyOrderData so JOIN so.approvers app WHERE app.userId = :approverUserId")
    List<SupplyOrderData> findByApproverUserId(@Param("approverUserId") String approverUserId);
}
