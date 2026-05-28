package co.com.datacom.dto.budget;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class BudgetResponseDto {
    private String id;
    private String name;

    @JsonProperty("fiscal_year")
    private Integer fiscalYear;

    @JsonProperty("responsible_area")
    private String responsibleArea;

    @JsonProperty("cost_center_id")
    private String costCenterId;

    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
