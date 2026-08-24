package co.com.datacom.domain.models.purchaseservice;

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
public class PurchaseService {
    private String id;
    private String idQuote;              // id_quote
    private List<String> purchaserIds;   // id_purchasers
    private List<String> supplierIds;    // id_proveedors
    private List<PurchaseServiceProduct> products;
    private Date createdAt;              // created_at
    private Date updatedAt;              // updated_at

    /**
     * Calcula el total de la orden de compra-servicio
     */
    public BigDecimal calculateTotal() {
        if (products == null || products.isEmpty()) {
            return BigDecimal.ZERO;
        }
        return products.stream()
                .map(PurchaseServiceProduct::total)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
