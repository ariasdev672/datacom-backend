package co.com.datacom.infrastructure.entryPoint.web.purchaseorder.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PurchaseOrderSummaryDTO {
    private String id;
    private String code;
    private String supplyOrderId;
    private String status;
    private Date createdAt;
    private String assignedToUserId;
    private String supplierId;
    private String quotationNumber;
    private String paymentTerms;
    private Date agreedDeliveryDate;
    private BigDecimal total;
    private int itemsCount;
}
