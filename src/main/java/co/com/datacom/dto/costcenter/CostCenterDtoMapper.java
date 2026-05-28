package co.com.datacom.dto.costcenter;

import co.com.datacom.domain.models.costcenter.CostCenter;
import org.springframework.stereotype.Component;

@Component
public class CostCenterDtoMapper {

    public CostCenter toDomain(CreateCostCenterDto dto) {
        return CostCenter.builder()
                .id(dto.getId())
                .code(dto.getCode())
                .name(dto.getName())
                .budget(dto.getBudget())
                .state(dto.getState())
                .build();
    }

    public CostCenterResponseDto toResponse(CostCenter domain) {
        return CostCenterResponseDto.builder()
                .id(domain.getId())
                .code(domain.getCode())
                .name(domain.getName())
                .budget(domain.getBudget())
                .state(domain.getState())
                .createdAt(domain.getCreatedAt())
                .updatedAt(domain.getUpdatedAt())
                .build();
    }
}
