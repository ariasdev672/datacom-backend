package co.com.datacom.domain.usecase.supplyorder;

import co.com.datacom.domain.models.supplyorder.SupplyOrder;
import co.com.datacom.domain.models.supplyorder.gateway.SupplyOrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.Date;

@Slf4j
@RequiredArgsConstructor
public class MarkOrderReceivedUseCase {
    private final SupplyOrderRepository repository;

    public void execute(String orderId, String assigneeUserId) {
        if (orderId == null || orderId.isBlank())
            throw new IllegalArgumentException("orderId requerido");
        if (assigneeUserId == null || assigneeUserId.isBlank())
            throw new IllegalArgumentException("assigneeUserId requerido");
        SupplyOrder order = repository.findById(orderId);
        if (order.getAssignment() == null
                || order.getAssignment().getUserId() == null
                || !assigneeUserId.equals(order.getAssignment().getUserId())) {
            throw new IllegalStateException("El usuario no es el asignado actual");
        }
        repository.markReceived(orderId, new Date());
        log.info("Orden {} marcada como recibida", orderId);
    }
}
