package co.com.datacom.dto.budget;

import co.com.datacom.domain.models.budget.Budget;
import org.springframework.stereotype.Component;

@Component
public class BudgetDtoMapper {

    public Budget toDomain(CreateBudgetDto dto) {
        return Budget.builder()
                .id(dto.getId())
                .name(dto.getName())
                .fiscalYear(dto.getFiscalYear())
                .responsibleArea(dto.getResponsibleArea())
                .costCenterId(dto.getCostCenterId())
                .status(dto.getStatus())
                .build();
    }

    public BudgetResponseDto toResponse(Budget domain) {
        return BudgetResponseDto.builder()
                .id(domain.getId())
                .name(domain.getName())
                .fiscalYear(domain.getFiscalYear())
                .responsibleArea(domain.getResponsibleArea())
                .costCenterId(domain.getCostCenterId())
                .status(domain.getStatus())
                .createdAt(domain.getCreatedAt())
                .updatedAt(domain.getUpdatedAt())
                .build();
    }
}
