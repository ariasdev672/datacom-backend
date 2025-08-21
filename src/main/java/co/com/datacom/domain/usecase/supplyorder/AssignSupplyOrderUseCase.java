package co.com.datacom.domain.usecase.supplyorder;

import co.com.datacom.domain.models.supplyorder.SupplyOrder;
import co.com.datacom.domain.models.supplyorder.SupplyOrderStatus;
import co.com.datacom.domain.models.supplyorder.SupplyOrderStatusCalculator;
import co.com.datacom.domain.models.supplyorder.gateway.SupplyOrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.Date;

@Slf4j
@RequiredArgsConstructor
public class AssignSupplyOrderUseCase {
    private final SupplyOrderRepository repository;

    public void execute(String orderId, String assigneeUserId) {
        if (orderId == null || orderId.isBlank())
            throw new IllegalArgumentException("orderId requerido");
        if (assigneeUserId == null || assigneeUserId.isBlank())
            throw new IllegalArgumentException("assigneeUserId requerido");

        SupplyOrder order = repository.findById(orderId);
        SupplyOrderStatus approvalStatus = SupplyOrderStatusCalculator.calculateStatus(order.getApprovers());
        if (approvalStatus != SupplyOrderStatus.APPROVED) {
            throw new IllegalStateException("La orden debe estar aprobada para asignarse");
        }
        repository.assignProcurement(orderId, assigneeUserId, new Date());
        log.info("Orden {} asignada a {}", orderId, assigneeUserId);
    }
}
