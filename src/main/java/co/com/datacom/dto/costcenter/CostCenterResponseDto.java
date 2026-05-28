package co.com.datacom.dto.costcenter;

import co.com.datacom.domain.models.costcenter.CostCenterState;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
public class CostCenterResponseDto {
    private String id;
    private String code;
    private String name;
    private BigDecimal budget;
    private CostCenterState state;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
