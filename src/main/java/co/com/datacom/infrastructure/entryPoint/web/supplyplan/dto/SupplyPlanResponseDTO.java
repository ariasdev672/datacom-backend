package co.com.datacom.infrastructure.entryPoint.web.supplyplan.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Calendar;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SupplyPlanResponseDTO {
    private String id;
    private String name;
    private String description;
    private String ownerId;
    private int year;
    private String status;
    private String statusDescription;
    private Calendar startDate;
    private Calendar endDate;
    private BigDecimal totalBudget;
    private BigDecimal usedBudget;
    private BigDecimal availableBudget;
    private Calendar createdAt;
    private Calendar updatedAt;
    private List<SupplyPlanItemResponseDTO> items;
} 