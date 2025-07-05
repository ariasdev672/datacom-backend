package co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.data;

import co.com.datacom.infrastructure.drivenAdapter.jpa.common.AuditField;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.io.Serializable;
import java.math.BigDecimal;
@Entity
@Table(name = "sp_supply_order_detail")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@ToString
public class SupplyOrderDetailData extends AuditField implements Serializable {
    private static final long serialVersionUID = 1L;

    @Column(name="product_name", nullable = false, length=150)
    private String productName;

    @Column(name="quantity", nullable = false)
    private int quantity;

    @Column(name="unit", nullable = false, length=5)
    private String unit;

    @Column(name="unit_price", columnDefinition="Decimal(10,2) default '0.00'")
    private BigDecimal unitPrice;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sp_supply_order_id")
    private SupplyOrderData supplyOrderData;
}
