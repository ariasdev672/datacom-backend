package co.com.datacom.infrastructure.drivenAdapter.jpa.supplyplan.data;

import co.com.datacom.domain.models.supplyplan.SupplyPlanStatus;
import co.com.datacom.infrastructure.drivenAdapter.jpa.common.AuditField;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

@Entity
@Table(name = "supply_plans")
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class SupplyPlanData extends AuditField {
    
    @Column(name = "name", nullable = false, length = 200)
    private String name;
    
    @Column(name = "description", columnDefinition = "TEXT")
    private String description;
    
    @Column(name = "owner_id", nullable = false)
    private String ownerId;
    
    @Column(name = "year", nullable = false)
    private int year;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private SupplyPlanStatus status;
    
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "start_date", nullable = false)
    private Calendar startDate;
    
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "end_date", nullable = false)
    private Calendar endDate;
    
    @OneToMany(mappedBy = "supplyPlanData", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private List<SupplyPlanItemData> items = new ArrayList<>();
    
    public void setItems(List<SupplyPlanItemData> items) {
        if (items == null) {
            this.items = new ArrayList<>();
        } else {
            this.items.clear();
            items.forEach(this::addItem);
        }
    }
    
    private void addItem(SupplyPlanItemData itemData) {
        this.items.add(itemData);
        itemData.setSupplyPlanData(this);
    }
} 