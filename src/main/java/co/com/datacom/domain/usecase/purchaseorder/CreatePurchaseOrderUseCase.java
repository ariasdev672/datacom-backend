package co.com.datacom.domain.usecase.purchaseorder;

import co.com.datacom.domain.models.purchaseorder.PurchaseOrder;
import co.com.datacom.domain.models.purchaseorder.PurchaseOrderStatus;
import co.com.datacom.domain.models.purchaseorder.gateway.PurchaseOrderRepository;
import co.com.datacom.domain.models.supplyorder.SupplyOrder;
import co.com.datacom.domain.models.shared.SupplierInfo;
import co.com.datacom.domain.models.supplyorder.SupplyOrderDetail;
import co.com.datacom.domain.models.supplyorder.gateway.SupplyOrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.Date;
import java.util.Objects;
import java.util.UUID;

@Slf4j
@RequiredArgsConstructor
public class CreatePurchaseOrderUseCase {

    private final PurchaseOrderRepository purchaseOrderRepository;
    private final SupplyOrderRepository supplyOrderRepository;

    public String execute(String supplyOrderId,
            String assignedToUserId,
            String createdByUserId,
            SupplierInfo supplier,
            java.util.List<SupplyOrderDetail> items,
            String quotationNumber,
            String paymentTerms) {
        log.info("[UC] Creación manual de PurchaseOrder para supplyOrderId={}", supplyOrderId);

        if (supplyOrderId == null || supplyOrderId.isBlank()) {
            throw new IllegalArgumentException("supplyOrderId es requerido");
        }
        if (assignedToUserId == null || assignedToUserId.isBlank()) {
            throw new IllegalArgumentException("assignedToUserId es requerido");
        }

        SupplyOrder so = supplyOrderRepository.findById(supplyOrderId);
        if (so == null) {
            throw new IllegalArgumentException("SupplyOrder no existe: " + supplyOrderId);
        }
        if (so.getState() != SupplyOrder.SupplyOrderState.PENDING_SUPPLY) {
            throw new IllegalStateException(
                    "La SupplyOrder no está lista para crear OC (estado=" + so.getState() + ")");
        }

        // Construir PO con datos proporcionados por el usuario (precargados pero
        // editables en el front)
        PurchaseOrder po = PurchaseOrder.builder()
                .id(UUID.randomUUID().toString())
                .code(null)
                .supplyOrderId(supplyOrderId)
                .status(PurchaseOrderStatus.QUOTING)
                .createdAt(new Date())
                .assignedToUserId(assignedToUserId)
                .supplier(supplier)
                .quotationNumber(quotationNumber)
                .paymentTerms(paymentTerms)
                .agreedDeliveryDate(null)
                .rejectionInfo(null)
                .items(items == null ? java.util.List.of() : items)
                .build();

        purchaseOrderRepository.createPurchaseOrder(po);
        return Objects.requireNonNullElse(po.getCode(), po.getId());
    }
}
