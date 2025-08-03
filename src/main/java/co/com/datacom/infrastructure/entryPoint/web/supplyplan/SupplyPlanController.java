package co.com.datacom.infrastructure.entryPoint.web.supplyplan;

import co.com.datacom.domain.models.supplyplan.SupplyPlan;
import co.com.datacom.domain.models.supplyplan.SupplyPlanItem;
import co.com.datacom.domain.usecase.supplyplan.*;
import co.com.datacom.infrastructure.entryPoint.web.supplyplan.dto.SupplyPlanItemRequestDTO;
import co.com.datacom.infrastructure.entryPoint.web.supplyplan.dto.SupplyPlanItemResponseDTO;
import co.com.datacom.infrastructure.entryPoint.web.supplyplan.dto.SupplyPlanRequestDTO;
import co.com.datacom.infrastructure.entryPoint.web.supplyplan.dto.SupplyPlanResponseDTO;
import co.com.datacom.infrastructure.entryPoint.web.supplyplan.mapper.SupplyPlanMapper;
import co.com.datacom.domain.models.shared.exceptions.BusinessException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Controller para gestionar planes de abastecimiento
 */
@RestController
@RequestMapping("/api/v1/supply-plans")
@RequiredArgsConstructor
@Slf4j
public class SupplyPlanController {

    private final CreateSupplyPlanUseCase createSupplyPlanUseCase;
    private final GetSupplyPlansUseCase getSupplyPlansUseCase;
    private final UpdateSupplyPlanUseCase updateSupplyPlanUseCase;
    private final DeleteSupplyPlanUseCase deleteSupplyPlanUseCase;
    private final SupplyPlanMapper supplyPlanMapper;

    /**
     * Obtener todos los planes activos para select del frontend
     */
    @GetMapping
    public ResponseEntity<List<SupplyPlanSelectDTO>> getAllActiveSupplyPlans() {
        try {
            log.info("Obteniendo todos los planes activos para select");
            
            List<SupplyPlan> activePlans = getSupplyPlansUseCase.getActivePlans();
            
            List<SupplyPlanSelectDTO> selectDTOs = activePlans.stream()
                    .map(this::toSelectDTO)
                    .collect(Collectors.toList());
            
            log.info("Planes activos obtenidos: {}", selectDTOs.size());
            return ResponseEntity.ok(selectDTOs);
            
        } catch (BusinessException e) {
            log.error("Error de negocio al obtener planes activos: {}", e.getMessage());
            throw e;
        } catch (Exception e) {
            log.error("Error al obtener planes activos", e);
            throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
        }
    }

    /**
     * Obtener todos los items de un plan específico
     */
    @GetMapping("/{planId}/items")
    public ResponseEntity<List<SupplyPlanItemResponseDTO>> getSupplyPlanItems(
            @PathVariable String planId,
            @RequestParam(required = false, defaultValue = "false") boolean activeOnly) {
        try {
            log.info("Obteniendo items del plan: {} (activeOnly: {})", planId, activeOnly);
            
            List<SupplyPlanItem> items;
            if (activeOnly) {
                items = getSupplyPlansUseCase.getActiveItemsByPlanId(planId);
            } else {
                items = getSupplyPlansUseCase.getItemsByPlanId(planId);
            }
            
            List<SupplyPlanItemResponseDTO> responseDTOs = items.stream()
                    .map(this::toItemDTO)
                    .collect(Collectors.toList());
            
            log.info("Items del plan obtenidos: {}", responseDTOs.size());
            return ResponseEntity.ok(responseDTOs);
            
        } catch (BusinessException e) {
            log.error("Error de negocio al obtener items del plan: {}", planId);
            throw e;
        } catch (Exception e) {
            log.error("Error al obtener items del plan: {}", planId, e);
            throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
        }
    }

    /**
     * Crear un nuevo plan de abastecimiento
     */
    @PostMapping
    public ResponseEntity<SupplyPlanResponseDTO> createSupplyPlan(@Valid @RequestBody SupplyPlanRequestDTO requestDTO) {
        try {
            log.info("Creando plan de abastecimiento: {}", requestDTO.getName());
            
            // Convertir DTO a comando
            var command = new CreateSupplyPlanUseCase.CreateSupplyPlanCommand(
                requestDTO.getName(),
                requestDTO.getDescription(),
                requestDTO.getOwnerId(),
                requestDTO.getYear(),
                requestDTO.getStartDate(),
                requestDTO.getEndDate(),
                requestDTO.getItems() != null ? 
                    requestDTO.getItems().stream()
                        .map(this::toDomainItem)
                        .collect(Collectors.toList()) : null
            );
            
            SupplyPlan createdPlan = createSupplyPlanUseCase.execute(command);
            SupplyPlanResponseDTO responseDTO = supplyPlanMapper.toDTO(createdPlan);
            
            log.info("Plan de abastecimiento creado exitosamente: {}", createdPlan.getId());
            return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
            
        } catch (BusinessException e) {
            log.error("Error de negocio al crear plan de abastecimiento: {}", e.getMessage());
            throw e;
        } catch (Exception e) {
            log.error("Error inesperado al crear plan de abastecimiento", e);
            throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
        }
    }

    /**
     * Obtener un plan de abastecimiento por ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<SupplyPlanResponseDTO> getSupplyPlanById(@PathVariable String id) {
        try {
            log.info("Obteniendo plan de abastecimiento por ID: {}", id);
            
            Optional<SupplyPlan> supplyPlanOpt = getSupplyPlansUseCase.getById(id);
            if (supplyPlanOpt.isEmpty()) {
                log.warn("Plan de abastecimiento no encontrado: {}", id);
                return ResponseEntity.notFound().build();
            }
            
            SupplyPlan supplyPlan = supplyPlanOpt.get();
            SupplyPlanResponseDTO responseDTO = supplyPlanMapper.toDTO(supplyPlan);
            
            log.info("Plan de abastecimiento obtenido: {}", id);
            return ResponseEntity.ok(responseDTO);
            
        } catch (BusinessException e) {
            log.error("Error de negocio al obtener plan de abastecimiento: {}", id);
            throw e;
        } catch (Exception e) {
            log.error("Error al obtener plan de abastecimiento: {}", id, e);
            throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
        }
    }

    /**
     * Actualizar un plan de abastecimiento
     */
    @PutMapping("/{id}")
    public ResponseEntity<SupplyPlanResponseDTO> updateSupplyPlan(
            @PathVariable String id,
            @Valid @RequestBody SupplyPlanRequestDTO requestDTO) {
        try {
            log.info("Actualizando plan de abastecimiento: {}", id);
            
            // Convertir DTO a comando
            var command = new UpdateSupplyPlanUseCase.UpdateSupplyPlanCommand(
                requestDTO.getName(),
                requestDTO.getDescription(),
                requestDTO.getStartDate(),
                requestDTO.getEndDate(),
                null // No cambiar estado en actualización básica
            );
            
            SupplyPlan updatedPlan = updateSupplyPlanUseCase.execute(id, command);
            SupplyPlanResponseDTO responseDTO = supplyPlanMapper.toDTO(updatedPlan);
            
            log.info("Plan de abastecimiento actualizado exitosamente: {}", id);
            return ResponseEntity.ok(responseDTO);
            
        } catch (BusinessException e) {
            log.error("Error de negocio al actualizar plan de abastecimiento: {}", id);
            throw e;
        } catch (Exception e) {
            log.error("Error al actualizar plan de abastecimiento: {}", id, e);
            throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
        }
    }

    /**
     * Eliminar un plan de abastecimiento
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSupplyPlan(@PathVariable String id) {
        try {
            log.info("Eliminando plan de abastecimiento: {}", id);
            
            deleteSupplyPlanUseCase.execute(id);
            
            log.info("Plan de abastecimiento eliminado exitosamente: {}", id);
            return ResponseEntity.noContent().build();
            
        } catch (BusinessException e) {
            log.error("Error de negocio al eliminar plan de abastecimiento: {}", id);
            throw e;
        } catch (Exception e) {
            log.error("Error al eliminar plan de abastecimiento: {}", id, e);
            throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
        }
    }

    /**
     * Método helper para convertir SupplyPlanItemRequestDTO a SupplyPlanItem
     */
    private SupplyPlanItem toDomainItem(SupplyPlanItemRequestDTO dto) {
        return SupplyPlanItem.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .totalBudget(dto.getTotalBudget())
                .startDate(dto.getStartDate())
                .endDate(dto.getEndDate())
                .build();
    }

    /**
     * Método helper para convertir SupplyPlan a SupplyPlanSelectDTO
     */
    private SupplyPlanSelectDTO toSelectDTO(SupplyPlan supplyPlan) {
        return SupplyPlanSelectDTO.builder()
                .id(supplyPlan.getId())
                .name(supplyPlan.getName())
                .year(supplyPlan.getYear())
                .status(supplyPlan.getStatus().name())
                .statusDescription(supplyPlan.getStatus().getDescription())
                .totalBudget(supplyPlan.getTotalBudget())
                .availableBudget(supplyPlan.getAvailableBudget())
                .build();
    }

    /**
     * Método helper para convertir SupplyPlanItem a SupplyPlanItemResponseDTO
     */
    private SupplyPlanItemResponseDTO toItemDTO(SupplyPlanItem item) {
        return SupplyPlanItemResponseDTO.builder()
                .id(item.getId())
                .planId(item.getPlanId())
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
     * DTO simplificado para select del frontend usando Lombok
     */
    @lombok.Data
    @lombok.Builder
    @lombok.NoArgsConstructor
    @lombok.AllArgsConstructor
    public static class SupplyPlanSelectDTO {
        private String id;
        private String name;
        private int year;
        private String status;
        private String statusDescription;
        private BigDecimal totalBudget;
        private BigDecimal availableBudget;
    }
} 