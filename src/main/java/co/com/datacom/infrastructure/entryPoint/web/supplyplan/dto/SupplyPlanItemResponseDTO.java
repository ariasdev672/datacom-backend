package co.com.datacom.infrastructure.entryPoint.web.supplyplan.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Calendar;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SupplyPlanItemResponseDTO {
    private String id;
    private String planId;
    private String name;
    private String description;
    private BigDecimal totalBudget;
    private BigDecimal usedBudget;
    private BigDecimal availableBudget;
    private Calendar startDate;
    private Calendar endDate;
    private boolean active;
} 