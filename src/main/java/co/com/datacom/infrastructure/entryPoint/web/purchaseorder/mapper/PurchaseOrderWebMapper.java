package co.com.datacom.infrastructure.entryPoint.web.purchaseorder.mapper;

import co.com.datacom.domain.models.purchaseorder.PurchaseOrder;
import co.com.datacom.infrastructure.entryPoint.web.purchaseorder.dto.PurchaseOrderSummaryDTO;
import org.springframework.stereotype.Component;

@Component
public class PurchaseOrderWebMapper {

    public PurchaseOrderSummaryDTO toSummaryDTO(PurchaseOrder order) {
        if (order == null) {
            return null;
        }

        return PurchaseOrderSummaryDTO.builder()
                .id(order.getId())
                .code(order.getCode())
                .supplyOrderId(order.getSupplyOrderId())
                .status(order.getStatus() != null ? order.getStatus().name() : null)
                .createdAt(order.getCreatedAt())
                .assignedToUserId(order.getAssignedToUserId())
                .supplierId(order.getSupplierId())
                .quotationNumber(order.getQuotationNumber())
                .paymentTerms(order.getPaymentTerms())
                .agreedDeliveryDate(order.getAgreedDeliveryDate())
                .total(order.calculateTotal())
                .itemsCount(order.getItems() != null ? order.getItems().size() : 0)
                .build();
    }
}
