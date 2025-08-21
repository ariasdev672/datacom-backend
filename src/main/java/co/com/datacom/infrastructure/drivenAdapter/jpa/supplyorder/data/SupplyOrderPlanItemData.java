package co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.data;

import co.com.datacom.infrastructure.drivenAdapter.jpa.common.AuditField;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;

@Entity
@Table(name = "supply_order_plan_items")
@Data
@EqualsAndHashCode(callSuper = false)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class SupplyOrderPlanItemData extends AuditField {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(name = "plan_item_id", nullable = false)
    private String planItemId;

    @Column(name = "percentage", nullable = false)
    private double percentage;

    @Column(name = "allocated_amount", nullable = false, precision = 19, scale = 2)
    private BigDecimal allocatedAmount;

    @Column(name = "plan_item_description", length = 500)
    private String planItemDescription;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "supply_order_id")
    private SupplyOrderData supplyOrderData;
}