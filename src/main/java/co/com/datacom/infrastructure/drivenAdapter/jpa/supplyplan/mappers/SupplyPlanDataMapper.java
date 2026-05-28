package co.com.datacom.infrastructure.drivenAdapter.jpa.supplyplan.mappers;

import co.com.datacom.domain.models.supplyplan.SupplyPlan;
import co.com.datacom.domain.models.supplyplan.SupplyPlanItem;
import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyplan.data.SupplyPlanData;
import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyplan.data.SupplyPlanItemData;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.stream.Collectors;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class SupplyPlanDataMapper {

    public static SupplyPlanData toData(SupplyPlan supplyPlan) {
        if (supplyPlan == null) {
            return null;
        }

        return SupplyPlanData.builder()
                .id(supplyPlan.getId())
                .name(supplyPlan.getName())
                .description(supplyPlan.getDescription())
                .ownerId(supplyPlan.getOwnerId())
                .year(supplyPlan.getYear())
                .status(supplyPlan.getStatus() != null ? supplyPlan.getStatus().name() : null)
                .startDate(supplyPlan.getStartDate())
                .endDate(supplyPlan.getEndDate())
                .items(supplyPlan.getItems() != null ?
                        supplyPlan.getItems().stream()
                                .map(SupplyPlanItemDataMapper::toData)
                                .collect(Collectors.toList()) : null)
                .build();
    }

    public static SupplyPlan toEntity(SupplyPlanData data) {
        if (data == null) {
            return null;
        }

        return SupplyPlan.builder()
                .id(data.getId())
                .name(data.getName())
                .description(data.getDescription())
                .ownerId(data.getOwnerId())
                .year(data.getYear())
                .status(parseSafeStatus(data.getStatus()))
                .startDate(data.getStartDate())
                .endDate(data.getEndDate())
                .items(data.getItems() != null ?
                        data.getItems().stream()
                                .map(SupplyPlanItemDataMapper::toEntity)
                                .collect(Collectors.toList()) : null)
                .createdAt(data.getCreatedAt() != null ? 
                        parseCalendar(data.getCreatedAt()) : null)
                .updatedAt(null) // AuditField no tiene updatedAt, se maneja automáticamente
                .build();
    }

    private static java.util.Calendar parseCalendar(String dateString) {
        try {
            java.util.Calendar cal = java.util.Calendar.getInstance();
            cal.setTime(java.text.SimpleDateFormat.getDateInstance().parse(dateString));
            return cal;
        } catch (Exception e) {
            return null;
        }
    }

    private static co.com.datacom.domain.models.supplyplan.SupplyPlanStatus parseSafeStatus(String statusStr) {
        if (statusStr == null || statusStr.trim().isEmpty()) {
            return co.com.datacom.domain.models.supplyplan.SupplyPlanStatus.PENDING;
        }
        try {
            return co.com.datacom.domain.models.supplyplan.SupplyPlanStatus.valueOf(statusStr.toUpperCase());
        } catch (IllegalArgumentException e) {
            if (statusStr.equalsIgnoreCase("pending")) return co.com.datacom.domain.models.supplyplan.SupplyPlanStatus.PENDING;
            return co.com.datacom.domain.models.supplyplan.SupplyPlanStatus.PENDING;
        }
    }
} 