package co.com.datacom.infrastructure.drivenAdapter.jpa.purchaseorder;

import co.com.datacom.infrastructure.drivenAdapter.jpa.purchaseorder.data.PurchaseOrderData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface PurchaseOrderDataRepository extends JpaRepository<PurchaseOrderData, String> {
    Optional<PurchaseOrderData> findBySupplyOrderId(String supplyOrderId);

    @Query("SELECT CAST(SUBSTRING(po.code, 4, 3) AS LONG) FROM PurchaseOrderData po WHERE po.code LIKE CONCAT('OCS-%-', :year) ORDER BY po.code DESC")
    java.util.List<Long> findLastSequenceByYear(@Param("year") int year);
}
