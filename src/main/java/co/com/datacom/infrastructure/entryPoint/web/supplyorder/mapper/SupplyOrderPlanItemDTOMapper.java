package co.com.datacom.infrastructure.entryPoint.web.supplyorder.mapper;

import co.com.datacom.domain.models.supplyorder.SupplyOrderPlanItem;
import co.com.datacom.infrastructure.entryPoint.web.supplyorder.dto.SupplyOrderPlanItemDTO;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class SupplyOrderPlanItemDTOMapper {

    public static SupplyOrderPlanItem toEntity(SupplyOrderPlanItemDTO dto) {
        if (dto == null) {
            return null;
        }

        return SupplyOrderPlanItem.builder()
                .id(dto.getId())
                .supplyOrderId(dto.getSupplyOrderId())
                .planItemId(dto.getPlanItemId())
                .percentage(dto.getPercentage())
                .allocatedAmount(dto.getAllocatedAmount())
                .planItemDescription(dto.getPlanItemDescription())
                .build();
    }

    public static SupplyOrderPlanItemDTO toDTO(SupplyOrderPlanItem entity) {
        if (entity == null) {
            return null;
        }

        return SupplyOrderPlanItemDTO.builder()
                .id(entity.getId())
                .supplyOrderId(entity.getSupplyOrderId())
                .planItemId(entity.getPlanItemId())
                .percentage(entity.getPercentage())
                .allocatedAmount(entity.getAllocatedAmount())
                .planItemDescription(entity.getPlanItemDescription())
                .build();
    }

    public static List<SupplyOrderPlanItemDTO> toDTOList(List<SupplyOrderPlanItem> entities) {
        if (entities == null) {
            return null;
        }
        return entities.stream()
                .map(SupplyOrderPlanItemDTOMapper::toDTO)
                .collect(java.util.stream.Collectors.toList());
    }
}