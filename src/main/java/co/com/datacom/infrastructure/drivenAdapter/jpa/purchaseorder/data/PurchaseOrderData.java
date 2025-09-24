package co.com.datacom.infrastructure.drivenAdapter.jpa.purchaseorder.data;

import co.com.datacom.domain.models.purchaseorder.PurchaseOrderStatus;
import co.com.datacom.infrastructure.drivenAdapter.jpa.common.AuditField;
import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.data.SupplierData;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

@Entity
@Table(name = "sp_purchase_order")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@ToString
public class PurchaseOrderData extends AuditField implements Serializable {
    private static final long serialVersionUID = 1L;

    @Column(name = "code", unique = true, nullable = false, length = 20)
    private String code;

    @Column(name = "supply_order_id", nullable = false, length = 36)
    private String supplyOrderId;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 30)
    private PurchaseOrderStatus status;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "created_at_ts", nullable = false)
    private Calendar createdAtTs;

    @Column(name = "assigned_to_user_id", nullable = false, length = 100)
    private String assignedToUserId;

    @Column(name = "supplier_id", length = 100)
    private String supplierId;

    @Column(name = "quotation_number", length = 50)
    private String quotationNumber;

    @Column(name = "payment_terms", length = 150)
    private String paymentTerms;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "agreed_delivery_date")
    private Calendar agreedDeliveryDate;

    @Column(name = "rejection_info", columnDefinition = "TEXT")
    private String rejectionInfo;

    @OneToMany(mappedBy = "purchaseOrder", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<PurchaseOrderItemData> items = new ArrayList<>();

    public void setItems(List<PurchaseOrderItemData> items) {
        if (items == null) {
            this.items = new ArrayList<>();
        } else {
            this.items.clear();
            items.forEach(this::addItem);
        }
    }

    private void addItem(PurchaseOrderItemData item) {
        this.items.add(item);
        item.setPurchaseOrder(this);
    }
}
