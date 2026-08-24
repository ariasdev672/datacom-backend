package co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder;

import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.data.SupplyOrderData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface SupplyOrderDataRepository extends JpaRepository<SupplyOrderData, String> {
    List<SupplyOrderData> findAll();

    @Query("SELECT DISTINCT so FROM SupplyOrderData so JOIN so.approvers app WHERE app.userId = :approverUserId AND app.approvalDate IS NULL ")
    List<SupplyOrderData> findByApproverUserId(@Param("approverUserId") String approverUserId);

    @Query("SELECT CAST(SUBSTRING(so.code, 5, 3) AS LONG) FROM SupplyOrderData so WHERE so.code LIKE CONCAT('RQ-%-', :year) ORDER BY so.code DESC")
    List<Long> findLastSequenceByYear(@Param("year") int year);

    // Órdenes completamente aprobadas: no existe aprobador sin decidir ni rechazado
    @Query("SELECT so FROM SupplyOrderData so WHERE NOT EXISTS (SELECT 1 FROM SupplyOrderApproverData app WHERE app.supplyOrderData = so AND (app.approvalDate IS NULL OR app.approved = FALSE))")
    List<SupplyOrderData> findFullyApproved();

    @Query("SELECT DISTINCT so FROM SupplyOrderData so LEFT JOIN FETCH so.details WHERE so.id = :orderId")
    java.util.Optional<SupplyOrderData> findByIdWithDetails(@Param("orderId") String orderId);

    @Query("SELECT DISTINCT so FROM SupplyOrderData so LEFT JOIN FETCH so.details WHERE NOT EXISTS (SELECT 1 FROM SupplyOrderApproverData app WHERE app.supplyOrderData = so AND (app.approvalDate IS NULL OR app.approved = FALSE))")
    List<SupplyOrderData> findFullyApprovedWithDetails();
}
