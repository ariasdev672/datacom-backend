package co.com.datacom.infrastructure.entryPoint.web.supplyplan.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Calendar;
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
    private Calendar startDate;
    private Calendar endDate;
    private List<SupplyPlanItemRequestDTO> items;
} 