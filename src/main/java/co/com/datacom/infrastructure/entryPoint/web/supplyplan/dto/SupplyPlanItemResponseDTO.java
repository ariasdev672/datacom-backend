package co.com.datacom.infrastructure.entryPoint.web.supplyplan.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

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
    private String startDate;
    private String endDate;
    private boolean active;
} 