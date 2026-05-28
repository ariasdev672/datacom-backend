package co.com.datacom.domain.usecase.purchaseorder;

import co.com.datacom.domain.models.purchaseorder.PurchaseOrder;
import co.com.datacom.domain.models.purchaseorder.PurchaseOrderStatus;
import co.com.datacom.domain.models.purchaseorder.gateway.PurchaseOrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequiredArgsConstructor
public class ClosePurchaseOrderUseCase {

    private final PurchaseOrderRepository purchaseOrderRepository;

    public void execute(String purchaseOrderId) {
        log.info("[UC] Cerrar PurchaseOrder: {}", purchaseOrderId);

        if (purchaseOrderId == null || purchaseOrderId.isBlank()) {
            throw new IllegalArgumentException("El ID de la orden de compra es requerido");
        }

        PurchaseOrder existing = purchaseOrderRepository.findById(purchaseOrderId)
                .orElseThrow(() -> new IllegalArgumentException("Orden de compra no encontrada"));

        if (existing.getStatus() == PurchaseOrderStatus.CLOSED) {
            log.info("[UC] La orden ya estaba cerrada: {}", purchaseOrderId);
            return;
        }
        if (existing.getStatus() == PurchaseOrderStatus.REJECTED) {
            throw new IllegalStateException("No es posible cerrar una orden de compra rechazada");
        }

        purchaseOrderRepository.updateStatus(purchaseOrderId, PurchaseOrderStatus.CLOSED);
        log.info("[UC] Orden de compra cerrada: {}", purchaseOrderId);
    }
}
