package co.com.datacom.domain.models.purchaseorder;

import co.com.datacom.domain.models.shared.SupplierInfo;
import co.com.datacom.domain.models.supplyorder.*;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Data
@Builder(toBuilder = true)
public class PurchaseOrder {
    private final String id;
    private final String code;
    private final String supplyOrderId; // ID de la orden de abastecimiento asociada
    private final PurchaseOrderStatus status;
    private final Date createdAt;

    private final String assignedToUserId; // gestión de abastecimiento
    private final String supplierId;
    private final SupplierInfo supplier; // información enriquecida del proveedor
    private final String quotationNumber;
    private final String paymentTerms;
    private final Date agreedDeliveryDate;

    private final String rejectionInfo; // motivo de rechazo (si aplica)
    private final List<SupplyOrderDetail> items;

    /**
     * Calcula el total de la orden
     */
    public BigDecimal calculateTotal() {
        if (items == null || items.isEmpty()) {
            return BigDecimal.ZERO;
        }
        return items.stream()
                .map(SupplyOrderDetail::total)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

}
