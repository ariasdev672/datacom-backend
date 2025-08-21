package co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.mappers;

import co.com.datacom.domain.models.supplyorder.SupplyOrderPlanItem;
import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.data.SupplyOrderPlanItemData;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class SupplyOrderPlanItemDataMapper {

    public static SupplyOrderPlanItemData toData(SupplyOrderPlanItem supplyOrderPlanItem) {
        if (supplyOrderPlanItem == null) {
            return null;
        }

        return SupplyOrderPlanItemData.builder()
                .id(supplyOrderPlanItem.getId())
                .planItemId(supplyOrderPlanItem.getPlanItemId())
                .percentage(supplyOrderPlanItem.getPercentage())
                .allocatedAmount(supplyOrderPlanItem.getAllocatedAmount())
                .planItemDescription(supplyOrderPlanItem.getPlanItemDescription())
                .build();
    }

    public static SupplyOrderPlanItem toEntity(SupplyOrderPlanItemData data) {
        if (data == null) {
            return null;
        }

        return SupplyOrderPlanItem.builder()
                .id(data.getId())
                .supplyOrderId(data.getId())
                .planItemId(data.getPlanItemId())
                .percentage(data.getPercentage())
                .allocatedAmount(data.getAllocatedAmount())
                .planItemDescription(data.getPlanItemDescription())
                .build();
    }
}