package co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.data;

import co.com.datacom.domain.models.supplyorder.ApprovalLevel;
import co.com.datacom.domain.models.supplyorder.SupplyOrder;
import co.com.datacom.infrastructure.drivenAdapter.jpa.common.AuditField;
import co.com.datacom.domain.models.supplyorder.ProcurementStatus;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

@Entity
@Table(name = "sp_supply_order")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@ToString
public class SupplyOrderData extends AuditField implements Serializable {
    private static final long serialVersionUID = 1L;

    @Column(name = "code", unique = true, nullable = false, length = 15)
    private String code;

    @Column(name = "description", nullable = false, length = 150)
    private String description;

    @Column(name = "subdireccion", nullable = false, length = 100)
    private String subdireccion;

    @Column(name = "available_budget", columnDefinition = "Decimal(10,2) default '0.00'")
    private BigDecimal availableBudget;

    @Enumerated(EnumType.STRING)
    @Column(name = "approval_level", nullable = false, length = 30)
    private ApprovalLevel approvalLevel; // ⭐ CAMBIO PRINCIPAL

    @Enumerated(EnumType.STRING)
    @Column(name = "state", nullable = false, length = 30)
    private SupplyOrder.SupplyOrderState state;

    @Column(name = "warranty", columnDefinition = "TEXT")
    private String warranty;

    @Column(name = "owner_user_id")
    private String ownerUserId;

    @Column(name = "address", length = 100)
    private String address;

    @Column(name = "contact", length = 100)
    private String contact;

    @Column(name = "cellphone", length = 15)
    private String cellphone;

    @Column(name = "ciudad", nullable = false, length = 50)
    private String ciudad;

    @Column(name = "departamento", nullable = false, length = 50)
    private String departamento;

    @Column(name = "departamento_id", length = 36)
    private String departamentoId;

    @Column(name = "departamento_nombre", length = 100)
    private String departamentoNombre;

    @Column(name = "area_nombre", length = 100)
    private String areaNombre;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "delivery_date", nullable = false)
    private Calendar deliveryDate;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;

    @OneToMany(mappedBy = "supplyOrderData", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<SupplyOrderDetailData> details = new ArrayList<>();

    public void setDetails(List<SupplyOrderDetailData> details) {
        if (details == null) {
            this.details = new ArrayList<>();
        } else {
            this.details.clear();
            details.forEach(this::addDetails);
        }
    }

    private void addDetails(SupplyOrderDetailData detail) {
        this.details.add(detail);
        detail.setSupplyOrderData(this);
    }

    @OneToMany(mappedBy = "supplyOrderData", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<SupplyOrderApproverData> approvers = new ArrayList<>();

    public void setApprovers(List<SupplyOrderApproverData> approvers) {
        if (approvers == null) {
            this.approvers = new ArrayList<>();
        } else {
            this.approvers.clear();
            approvers.forEach(this::addApprovers);
        }
    }

    private void addApprovers(SupplyOrderApproverData approverData) {
        this.approvers.add(approverData);
        approverData.setSupplyOrderData(this);
    }

    @OneToMany(mappedBy = "supplyOrderData", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<SupplyOrderPlanItemData> planItems = new ArrayList<>();

    public void setPlanItems(List<SupplyOrderPlanItemData> planItems) {
        if (planItems == null) {
            this.planItems = new ArrayList<>();
        } else {
            this.planItems.clear();
            planItems.forEach(this::addPlanItem);
        }
    }

    private void addPlanItem(SupplyOrderPlanItemData planItemData) {
        this.planItems.add(planItemData);
        planItemData.setSupplyOrderData(this);
    }

    // ====== Campos para proceso de abastecimiento
    @Enumerated(EnumType.STRING)
    @Column(name = "proc_status", length = 20)
    private ProcurementStatus procurementStatus;

    @Column(name = "proc_assignee_user_id")
    private String procurementAssigneeUserId;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "proc_assignment_date")
    private Calendar procurementAssignmentDate;

    // Campos supplier y satisfactionReceipt removidos; ahora se manejan fuera del
    // entity

}
