package co.com.datacom.infrastructure.entryPoint.web.supplyplan.mapper;

import co.com.datacom.domain.models.supplyplan.SupplyPlan;
import co.com.datacom.domain.models.supplyplan.SupplyPlanItem;
import co.com.datacom.infrastructure.entryPoint.web.supplyplan.dto.SupplyPlanRequestDTO;
import co.com.datacom.infrastructure.entryPoint.web.supplyplan.dto.SupplyPlanResponseDTO;
import co.com.datacom.infrastructure.entryPoint.web.supplyplan.dto.SupplyPlanItemRequestDTO;
import co.com.datacom.infrastructure.entryPoint.web.supplyplan.dto.SupplyPlanItemResponseDTO;
import org.springframework.stereotype.Component;

import java.util.Calendar;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Mapper para convertir entre SupplyPlan domain model y DTOs
 */
@Component
public class SupplyPlanMapper {

    /**
     * Convierte SupplyPlanRequestDTO a SupplyPlan domain model
     */
    public SupplyPlan toDomain(SupplyPlanRequestDTO dto) {
        if (dto == null) {
            return null;
        }

        List<SupplyPlanItem> items = null;
        if (dto.getItems() != null) {
            items = dto.getItems().stream()
                    .map(this::toDomainItem)
                    .collect(Collectors.toList());
        }

        return SupplyPlan.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .ownerId(dto.getOwnerId())
                .year(dto.getYear())
                .startDate(dto.getStartDate())
                .endDate(dto.getEndDate())
                .items(items)
                .build();
    }

    /**
     * Convierte SupplyPlan domain model a SupplyPlanResponseDTO
     */
    public SupplyPlanResponseDTO toDTO(SupplyPlan supplyPlan) {
        if (supplyPlan == null) {
            return null;
        }

        List<SupplyPlanItemResponseDTO> items = null;
        if (supplyPlan.getItems() != null) {
            items = supplyPlan.getItems().stream()
                    .map(this::toDTOItem)
                    .collect(Collectors.toList());
        }

        return SupplyPlanResponseDTO.builder()
                .id(supplyPlan.getId())
                .name(supplyPlan.getName())
                .description(supplyPlan.getDescription())
                .ownerId(supplyPlan.getOwnerId())
                .year(supplyPlan.getYear())
                .status(supplyPlan.getStatus().name())
                .statusDescription(supplyPlan.getStatus().getDescription())
                .startDate(supplyPlan.getStartDate())
                .endDate(supplyPlan.getEndDate())
                .totalBudget(supplyPlan.getTotalBudget())
                .usedBudget(supplyPlan.getUsedBudget())
                .availableBudget(supplyPlan.getAvailableBudget())
                .items(items)
                .createdAt(supplyPlan.getCreatedAt())
                .updatedAt(supplyPlan.getUpdatedAt())
                .build();
    }

    /**
     * Convierte SupplyPlanItemRequestDTO a SupplyPlanItem domain model
     */
    private SupplyPlanItem toDomainItem(SupplyPlanItemRequestDTO dto) {
        if (dto == null) {
            return null;
        }

        return SupplyPlanItem.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .totalBudget(dto.getTotalBudget())
                .startDate(dto.getStartDate())
                .endDate(dto.getEndDate())
                .build();
    }

    /**
     * Convierte SupplyPlanItem domain model a SupplyPlanItemResponseDTO
     */
    private SupplyPlanItemResponseDTO toDTOItem(SupplyPlanItem item) {
        if (item == null) {
            return null;
        }

        return SupplyPlanItemResponseDTO.builder()
                .id(item.getId())
                .name(item.getName())
                .description(item.getDescription())
                .totalBudget(item.getTotalBudget())
                .usedBudget(item.getUsedBudget())
                .availableBudget(item.getAvailableBudget())
                .startDate(item.getStartDate())
                .endDate(item.getEndDate())
                .active(item.isActive())
                .build();
    }

    /**
     * Convierte lista de SupplyPlan a lista de SupplyPlanResponseDTO
     */
    public List<SupplyPlanResponseDTO> toDTOList(List<SupplyPlan> supplyPlans) {
        if (supplyPlans == null) {
            return null;
        }

        return supplyPlans.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
} 