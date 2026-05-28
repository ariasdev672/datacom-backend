package co.com.datacom.infrastructure.entryPoint.web.supplyplan.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SupplyPlanRequestDTO {
    private String id;
    private String name;
    private String description;
    private String ownerId;
    private int year;
    private String status;
    private String startDate;
    private String endDate;
    private List<SupplyPlanItemRequestDTO> items;
} 