package co.com.datacom.dto.budget;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
public class BudgetDetailResponseDto {
    private String id;

    @JsonProperty("budget_id")
    private String budgetId;

    @JsonProperty("area_name")
    private String areaName;

    private String description;

    private Integer quantity;

    @JsonProperty("spent_amount")
    private BigDecimal spentAmount;

    @JsonProperty("order_total")
    private BigDecimal orderTotal;

    @JsonProperty("detail_date")
    private LocalDate detailDate;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
