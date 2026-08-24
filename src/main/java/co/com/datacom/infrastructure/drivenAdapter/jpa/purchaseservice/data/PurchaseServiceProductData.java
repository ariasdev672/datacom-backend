package co.com.datacom.infrastructure.drivenAdapter.jpa.purchaseservice.data;

import co.com.datacom.infrastructure.drivenAdapter.jpa.common.AuditField;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

import java.io.Serializable;
import java.math.BigDecimal;

@Entity
@Table(name = "purchase_service_products")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@ToString
public class PurchaseServiceProductData extends AuditField implements Serializable {
    private static final long serialVersionUID = 1L;

    @Column(name = "product_name", nullable = false, length = 150)
    private String productName;

    @Column(name = "quantity", nullable = false)
    private int quantity;

    @Column(name = "unit_price", columnDefinition = "Decimal(10,2) default '0.00'")
    private BigDecimal unitPrice;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "purchase_service_id")
    private PurchaseServiceData purchaseServiceData;
}
