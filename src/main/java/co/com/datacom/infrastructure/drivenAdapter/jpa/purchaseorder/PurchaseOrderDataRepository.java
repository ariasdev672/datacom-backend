package co.com.datacom.infrastructure.drivenAdapter.jpa.purchaseorder;

import co.com.datacom.infrastructure.drivenAdapter.jpa.purchaseorder.data.PurchaseOrderData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface PurchaseOrderDataRepository extends JpaRepository<PurchaseOrderData, String> {
    @Query("SELECT DISTINCT po FROM PurchaseOrderData po LEFT JOIN FETCH po.items")
    List<PurchaseOrderData> findAllWithItems();

    @Query("SELECT po FROM PurchaseOrderData po LEFT JOIN FETCH po.items WHERE po.id = :id")
    Optional<PurchaseOrderData> findByIdWithItems(@Param("id") String id);

    Optional<PurchaseOrderData> findBySupplyOrderId(String supplyOrderId);

    @Query("SELECT CAST(SUBSTRING(po.code, 5, 3) AS LONG) FROM PurchaseOrderData po WHERE po.code LIKE CONCAT('OCS-%-', :year) ORDER BY po.code DESC")
    java.util.List<Long> findLastSequenceByYear(@Param("year") int year);

    boolean existsByCode(String code);
}
