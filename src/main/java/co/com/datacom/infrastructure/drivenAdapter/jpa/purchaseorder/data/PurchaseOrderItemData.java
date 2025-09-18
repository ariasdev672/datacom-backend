package co.com.datacom.infrastructure.drivenAdapter.jpa.purchaseorder.data;

import co.com.datacom.infrastructure.drivenAdapter.jpa.common.AuditField;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.io.Serializable;
import java.math.BigDecimal;

@Entity
@Table(name = "sp_purchase_order_item")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@ToString
public class PurchaseOrderItemData extends AuditField implements Serializable {
    private static final long serialVersionUID = 1L;

    @Column(name = "supply_order_detail_id", length = 36)
    private String supplyOrderDetailId;

    @Column(name = "description", nullable = false, length = 200)
    private String description;

    @Column(name = "brand_model", length = 100)
    private String brandModel;

    @Column(name = "quantity", nullable = false)
    private int quantity;

    @Column(name = "unit_of_measure", nullable = false, length = 10)
    private String unitOfMeasure;

    @Column(name = "unit_price", columnDefinition = "Decimal(12,2) default '0.00'")
    private BigDecimal unitPrice;

    @Column(name = "discount", columnDefinition = "Decimal(12,2) default '0.00'")
    private BigDecimal discount;

    @Column(name = "tax", columnDefinition = "Decimal(12,2) default '0.00'")
    private BigDecimal tax;

    @Column(name = "line_total", columnDefinition = "Decimal(12,2) default '0.00'")
    private BigDecimal lineTotal;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "purchase_order_id")
    private PurchaseOrderData purchaseOrder;
}
