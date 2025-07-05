package co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.data;

import co.com.datacom.infrastructure.drivenAdapter.jpa.common.AuditField;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.io.Serializable;

@Entity
@Table(name = "sp_supply_order_project")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@ToString
public class SupplyOrderProjectData extends AuditField implements Serializable {
    private static final long serialVersionUID = 1L;

    @Column(length = 36, nullable = false, updatable = false)
    private String projectId;

    @Column(name="percentage", columnDefinition="Decimal(10,2) default '0.00'")
    private double percentage;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sp_supply_order_id")
    private SupplyOrderData supplyOrderData;
}
