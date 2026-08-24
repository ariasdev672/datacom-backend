package co.com.datacom.domain.usecase.purchaseorder;

import co.com.datacom.domain.models.purchaseorder.PurchaseOrder;
import co.com.datacom.domain.models.purchaseorder.PurchaseOrderStatus;
import co.com.datacom.domain.models.purchaseorder.gateway.PurchaseOrderRepository;
import co.com.datacom.domain.models.supplyorder.SupplyOrderDetail;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@Slf4j
@RequiredArgsConstructor
public class UpdatePurchaseOrderUseCase {

    private final PurchaseOrderRepository purchaseOrderRepository;

    public PurchaseOrder execute(
            String id,
            String assignedToUserId,
            String supplierId,
            String status,
            String quotationNumber,
            String paymentTerms,
            String agreedDeliveryDate,
            List<SupplyOrderDetail> items) {
        log.info("[UC] Actualización de PurchaseOrder id={}", id);

        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("id es requerido");
        }
        if (assignedToUserId == null || assignedToUserId.isBlank()) {
            throw new IllegalArgumentException("assignedToUserId es requerido");
        }

        PurchaseOrder existing = purchaseOrderRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("PurchaseOrder no encontrada: " + id));

        if (existing.getStatus() == PurchaseOrderStatus.CLOSED) {
            throw new IllegalStateException("No se puede editar una orden de compra cerrada");
        }

        PurchaseOrderStatus newStatus = existing.getStatus();
        if (status != null && !status.isBlank()) {
            try {
                newStatus = PurchaseOrderStatus.valueOf(status.trim().toUpperCase());
            } catch (IllegalArgumentException ex) {
                throw new IllegalArgumentException("Estado inválido: " + status);
            }
        }

        PurchaseOrder updated = existing.toBuilder()
                .assignedToUserId(assignedToUserId)
                .supplierId(supplierId)
                .status(newStatus)
                .quotationNumber(quotationNumber)
                .paymentTerms(paymentTerms)
                .agreedDeliveryDate(parseDate(agreedDeliveryDate))
                .items(items == null ? existing.getItems() : items)
                .build();

        purchaseOrderRepository.update(updated);
        return purchaseOrderRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException("PurchaseOrder no encontrada tras actualizar: " + id));
    }

    private Date parseDate(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        try {
            return new SimpleDateFormat("yyyy-MM-dd").parse(value.trim());
        } catch (ParseException ex) {
            throw new IllegalArgumentException("Fecha de entrega inválida. Use formato yyyy-MM-dd");
        }
    }
}
