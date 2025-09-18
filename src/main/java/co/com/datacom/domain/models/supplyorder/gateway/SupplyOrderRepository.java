package co.com.datacom.domain.models.supplyorder.gateway;

import co.com.datacom.domain.models.supplyorder.SatisfactionReceipt;
import co.com.datacom.domain.models.shared.SupplierInfo;
import co.com.datacom.domain.models.supplyorder.SupplyOrder;

import java.util.Date;
import java.util.List;

public interface SupplyOrderRepository {
    void createSupplyOrder(SupplyOrder supplyOrder);

    List<SupplyOrder> findByOwnerUserId(String ownerUserId);

    List<SupplyOrder> findByApproverUserId(String approverUserId);

    void updateSupplyOrderApprover(String orderId, String approverId, boolean approved, Date approvalDate,
            String rejectionReason);

    void updateSupplyOrder(SupplyOrder supplyOrder);

    SupplyOrder findById(String orderId);

    void cancelSupplyOrder(String orderId, String owner);

    // Reactivar para un aprobador específico (reset de decisión y estado)
    void reactivateForApprover(String orderId, String approverId, Date reactivatedAt);

    // ===== Nuevas operaciones de abastecimiento
    void assignProcurement(String orderId, String assigneeUserId, Date assignedAt);

    void rejectAssignment(String orderId, String assigneeUserId, String reason, Date rejectedAt);

    void updateSupplier(String orderId, SupplierInfo supplierInfo);

    void markReceived(String orderId, Date receivedAt);

    void saveSatisfactionReceipt(String orderId, SatisfactionReceipt receipt);

    List<SupplyOrder> findByAssigneeUserId(String assigneeUserId);

    List<SupplyOrder> findFullyApproved();

}
