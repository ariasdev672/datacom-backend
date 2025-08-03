package co.com.datacom.infrastructure.drivenAdapter.jpa.supplyplan.mappers;

import co.com.datacom.domain.models.supplyplan.SupplyPlanItem;
import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyplan.data.SupplyPlanItemData;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class SupplyPlanItemDataMapper {

    public static SupplyPlanItemData toData(SupplyPlanItem supplyPlanItem) {
        if (supplyPlanItem == null) {
            return null;
        }

        return SupplyPlanItemData.builder()
                .id(supplyPlanItem.getId())
                .planId(supplyPlanItem.getPlanId())
                .name(supplyPlanItem.getName())
                .description(supplyPlanItem.getDescription())
                .totalBudget(supplyPlanItem.getTotalBudget())
                .usedBudget(supplyPlanItem.getUsedBudget())
                .startDate(supplyPlanItem.getStartDate())
                .endDate(supplyPlanItem.getEndDate())
                .active(supplyPlanItem.isActive())
                .build();
    }

    public static SupplyPlanItem toEntity(SupplyPlanItemData data) {
        if (data == null) {
            return null;
        }

        return SupplyPlanItem.builder()
                .id(data.getId())
                .planId(data.getPlanId())
                .name(data.getName())
                .description(data.getDescription())
                .totalBudget(data.getTotalBudget())
                .usedBudget(data.getUsedBudget())
                .startDate(data.getStartDate())
                .endDate(data.getEndDate())
                .active(data.isActive())
                .build();
    }
} 