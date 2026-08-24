package co.com.datacom.infrastructure.entryPoint.web.supplyplan.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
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
    private String startDate;
    private String endDate;
    private BigDecimal totalBudget;
    private BigDecimal usedBudget;
    private BigDecimal availableBudget;
    private String createdAt;
    private String updatedAt;
    private List<SupplyPlanItemResponseDTO> items;
    private List<String> warnings;
} 