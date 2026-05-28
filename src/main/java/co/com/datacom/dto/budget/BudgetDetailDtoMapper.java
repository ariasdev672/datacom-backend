package co.com.datacom.dto.budget;

import co.com.datacom.domain.models.budget.BudgetDetail;
import org.springframework.stereotype.Component;

@Component
public class BudgetDetailDtoMapper {

    public BudgetDetail toDomain(String budgetId, CreateBudgetDetailDto dto) {
        return BudgetDetail.builder()
                .budgetId(budgetId)
                .areaName(dto.getAreaName())
                .description(dto.getDescription())
                .quantity(dto.getQuantity())
                .spentAmount(dto.getSpentAmount())
                .orderTotal(dto.getOrderTotal())
                .build();
    }

    public void applyUpdate(BudgetDetail existing, CreateBudgetDetailDto dto) {
        existing.setAreaName(dto.getAreaName().trim());
        existing.setDescription(dto.getDescription().trim());
        existing.setQuantity(dto.getQuantity());
        existing.setSpentAmount(dto.getSpentAmount());
        existing.setOrderTotal(dto.getOrderTotal());
    }

    public BudgetDetailResponseDto toResponse(BudgetDetail domain) {
        return BudgetDetailResponseDto.builder()
                .id(domain.getId())
                .budgetId(domain.getBudgetId())
                .areaName(domain.getAreaName())
                .description(domain.getDescription())
                .quantity(domain.getQuantity())
                .spentAmount(domain.getSpentAmount())
                .orderTotal(domain.getOrderTotal())
                .detailDate(domain.getDetailDate())
                .createdAt(domain.getCreatedAt())
                .updatedAt(domain.getUpdatedAt())
                .build();
    }
}
