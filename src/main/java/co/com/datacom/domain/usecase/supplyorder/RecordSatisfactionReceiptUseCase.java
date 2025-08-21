package co.com.datacom.domain.usecase.supplyorder;

import co.com.datacom.domain.models.supplyorder.SatisfactionReceipt;
import co.com.datacom.domain.models.supplyorder.SupplyOrder;
import co.com.datacom.domain.models.supplyorder.gateway.SupplyOrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequiredArgsConstructor
public class RecordSatisfactionReceiptUseCase {
    private final SupplyOrderRepository repository;

    public void execute(String orderId, String ownerUserId, SatisfactionReceipt receipt) {
        if (orderId == null || orderId.isBlank())
            throw new IllegalArgumentException("orderId requerido");
        if (ownerUserId == null || ownerUserId.isBlank())
            throw new IllegalArgumentException("ownerUserId requerido");
        if (receipt == null)
            throw new IllegalArgumentException("receipt requerido");

        SupplyOrder order = repository.findById(orderId);
        if (!ownerUserId.equals(order.getOwnerUserId())) {
            throw new IllegalStateException("Solo el dueño de la orden puede registrar el recibo");
        }
        repository.saveSatisfactionReceipt(orderId, receipt);
        log.info("Recibo de satisfacción registrado para orden {}", orderId);
    }
}
