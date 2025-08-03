package co.com.datacom.infrastructure.drivenAdapter.jpa.supplyplan.data;

import co.com.datacom.infrastructure.drivenAdapter.jpa.common.AuditField;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.util.Calendar;

@Entity
@Table(name = "supply_plan_items")
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class SupplyPlanItemData extends AuditField {
    
    @Column(name = "plan_id", nullable = false)
    private String planId;
    
    @Column(name = "name", nullable = false, length = 200)
    private String name;
    
    @Column(name = "description", columnDefinition = "TEXT")
    private String description;
    
    @Column(name = "total_budget", nullable = false, precision = 19, scale = 2)
    private BigDecimal totalBudget;
    
    @Column(name = "used_budget", nullable = false, precision = 19, scale = 2)
    private BigDecimal usedBudget;
    
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "start_date", nullable = false)
    private Calendar startDate;
    
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "end_date", nullable = false)
    private Calendar endDate;
    
    @Column(name = "active", nullable = false)
    private boolean active;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "plan_id", insertable = false, updatable = false)
    private SupplyPlanData supplyPlanData;
    
    public void setSupplyPlanData(SupplyPlanData supplyPlanData) {
        this.supplyPlanData = supplyPlanData;
    }
    
    public void setUsedBudget(java.math.BigDecimal usedBudget) {
        this.usedBudget = usedBudget;
    }
} 