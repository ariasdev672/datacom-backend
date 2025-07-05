package co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.data;

import co.com.datacom.infrastructure.drivenAdapter.jpa.common.AuditField;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.io.Serializable;
import java.util.Date;

@Entity
@Table(name = "sp_supply_order_approver")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@ToString
public class SupplyOrderApproverData extends AuditField implements Serializable {
    private static final long serialVersionUID = 1L;

    @Column(name="user_id", nullable = false)
    private String userId;

    @Column(name="email", nullable = false, length=255)
    private String email;

    @Column(name="user_position", nullable = false, length=50)
    private String userPosition;

    @Column(name = "approved", columnDefinition = "tinyint(1) default 1")
    private boolean approved;

    @Column(name = "approval_date")
    private Date approvalDate;

    @Column(name = "rejection_reason", length = 500)
    private String rejectionReason;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sp_supply_order_id")
    private SupplyOrderData supplyOrderData;
}
