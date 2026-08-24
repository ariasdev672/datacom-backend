package co.com.datacom.infrastructure.entryPoint.web.purchaseservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Data
@Builder(toBuilder = true)
@AllArgsConstructor
@NoArgsConstructor
public class PurchaseServiceResponse {
    private String id;
    private String idQuote;              // id_quote
    private List<String> purchaserIds;   // id_purchasers
    private List<String> supplierIds;    // id_proveedors
    private List<PurchaseServiceProductResponse> products;
    private Date createdAt;              // created_at
    private Date updatedAt;              // updated_at
    private BigDecimal total;

    @Data
    @Builder(toBuilder = true)
    @AllArgsConstructor
    @NoArgsConstructor
    public static class PurchaseServiceProductResponse {
        private String id;
        private String productName;
        private int quantity;
        private BigDecimal unitPrice;
        private BigDecimal total;
    }
}
