package co.com.datacom.infrastructure.entryPoint.web.supplyplan;

import co.com.datacom.domain.models.supplyplan.SupplyPlan;
import co.com.datacom.domain.models.supplyplan.SupplyPlanItem;
import co.com.datacom.domain.usecase.supplyplan.*;
import co.com.datacom.infrastructure.entryPoint.web.supplyplan.dto.SupplyPlanItemRequestDTO;
import co.com.datacom.infrastructure.entryPoint.web.supplyplan.dto.SupplyPlanItemResponseDTO;
import co.com.datacom.infrastructure.entryPoint.web.supplyplan.dto.SupplyPlanRequestDTO;
import co.com.datacom.infrastructure.entryPoint.web.supplyplan.dto.SupplyPlanResponseDTO;
import co.com.datacom.infrastructure.entryPoint.web.supplyplan.dto.UpdateSupplyPlanStatusDTO;
import co.com.datacom.infrastructure.entryPoint.web.supplyplan.mapper.SupplyPlanMapper;
import co.com.datacom.domain.models.shared.exceptions.BusinessException;
import co.com.datacom.domain.models.supplyplan.SupplyPlanStatus;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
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

    private final ObjectMapper objectMapper;

    /**
     * Obtener todos los planes para select del frontend
     */
    @GetMapping
    public ResponseEntity<List<SupplyPlanSelectDTO>> getAllSupplyPlans() {
        try {
            log.info("Obteniendo todos los planes para select");
            
            List<SupplyPlan> planes = getSupplyPlansUseCase.getAllPlans();
            
            List<SupplyPlanSelectDTO> selectDTOs = planes.stream()
                    .map(this::toSelectDTO)
                    .collect(Collectors.toList());

            String json = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(selectDTOs);
            log.info("Planes obtenidos: {}", selectDTOs.size());
            log.info("JSON del plan de abastecimiento: \n {}", json);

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
    public ResponseEntity<?> createSupplyPlan(@Valid @RequestBody SupplyPlanRequestDTO requestDTO) {
        try {
            log.info("Creando plan de abastecimiento: {}", requestDTO.getName());
            
            // Verificar si el líder ya tiene planes activos en el mismo año (para advertencia)
            List<SupplyPlan> existingOwnerPlans = getSupplyPlansUseCase.getByOwnerId(requestDTO.getOwnerId()).stream()
                    .filter(p -> p.getYear() == requestDTO.getYear() && p.isActive())
                    .collect(Collectors.toList());

            // Convertir DTO a comando
            var command = new CreateSupplyPlanUseCase.CreateSupplyPlanCommand(
                requestDTO.getName(),
                requestDTO.getDescription(),
                requestDTO.getOwnerId(),
                requestDTO.getYear(),
                supplyPlanMapper.parseDate(requestDTO.getStartDate()),
                supplyPlanMapper.parseDate(requestDTO.getEndDate()),
                requestDTO.getItems() != null ? 
                    requestDTO.getItems().stream()
                        .map(this::toDomainItem)
                        .collect(Collectors.toList()) : null
            );
            
            SupplyPlan createdPlan = createSupplyPlanUseCase.execute(command);
            SupplyPlanResponseDTO responseDTO = supplyPlanMapper.toDTO(createdPlan);

            // Construir advertencias psicológicamente empáticas
            if (!existingOwnerPlans.isEmpty()) {
                String nombreLider = requestDTO.getOwnerId();
                int totalPlanes = existingOwnerPlans.size() + 1;
                responseDTO.setWarnings(List.of(
                    "Identificamos que el líder \"" + nombreLider + "\" ya cuenta con "
                        + existingOwnerPlans.size() + " plan(es) activo(s) en el año " + requestDTO.getYear() + ". "
                        + "Este nuevo plan se sumará a los existentes. "
                        + "Le recomendamos revisar la distribución de recursos entre todos los planes para asegurar una gestión equilibrada."
                ));
                log.info("Advertencia: el líder {} ya tiene {} plan(es) activo(s) en {}. Se creó el plan adicional {}.",
                        nombreLider, existingOwnerPlans.size(), requestDTO.getYear(), createdPlan.getId());
            }
            
            log.info("Plan de abastecimiento creado exitosamente: {}", createdPlan.getId());
            return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
            
        } catch (BusinessException e) {
            log.error("Error de negocio al crear plan de abastecimiento: {}", e.getMessage());
            throw e;
        } catch (IllegalArgumentException e) {
            log.error("Validación al crear plan de abastecimiento: {}", e.getMessage());
            return ResponseEntity.badRequest().body(
                    Map.of(
                            "error", Map.of(
                                    "code", "VALIDATION_ERROR",
                                    "message", e.getMessage()
                            )
                    ));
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
                supplyPlanMapper.parseDate(requestDTO.getStartDate()),
                supplyPlanMapper.parseDate(requestDTO.getEndDate()),
                requestDTO.getStatus() != null ? SupplyPlanStatus.valueOf(requestDTO.getStatus().toUpperCase()) : null
            );
            
            SupplyPlan updatedPlan = updateSupplyPlanUseCase.execute(id, command);
            SupplyPlanResponseDTO responseDTO = supplyPlanMapper.toDTO(updatedPlan);
            
            log.info("Plan de abastecimiento actualizado exitosamente: {}", id);
            return ResponseEntity.ok(responseDTO);
            
        } catch (BusinessException e) {
            log.error("Error de negocio al actualizar plan de abastecimiento: {}", id);
            throw e;
        } catch (IllegalArgumentException e) {
            log.error("Estado no válido al actualizar plan de abastecimiento: {}", requestDTO.getStatus());
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            log.error("Error al actualizar plan de abastecimiento: {}", id, e);
            throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
        }
    }

    /**
     * Actualizar el estado de un plan de abastecimiento
     */
    @PatchMapping("/{id}/status")
    public ResponseEntity<SupplyPlanResponseDTO> updateSupplyPlanStatus(
            @PathVariable String id,
            @Valid @RequestBody UpdateSupplyPlanStatusDTO statusDTO) {
        try {
            log.info("Actualizando estado del plan de abastecimiento: {} -> {}", id, statusDTO.getStatus());
            var command = new UpdateSupplyPlanUseCase.UpdateSupplyPlanCommand(
                null,
                null,
                null,
                null,
                SupplyPlanStatus.valueOf(statusDTO.getStatus().toUpperCase())
            );

            SupplyPlan updatedPlan = updateSupplyPlanUseCase.execute(id, command);
            SupplyPlanResponseDTO responseDTO = supplyPlanMapper.toDTO(updatedPlan);
            return ResponseEntity.ok(responseDTO);
        } catch (BusinessException e) {
            log.error("Error de negocio al actualizar estado del plan de abastecimiento: {}", id);
            throw e;
        } catch (IllegalArgumentException e) {
            log.error("Estado no válido al actualizar estado del plan de abastecimiento: {}", statusDTO.getStatus());
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            log.error("Error al actualizar estado del plan de abastecimiento: {}", id, e);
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
            
        } catch (BusinessException | co.com.datacom.util.BusinessException e) {
            log.error("Error de negocio al eliminar plan de abastecimiento {}: {}", id, e.getMessage());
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
                .startDate(supplyPlanMapper.parseDate(dto.getStartDate()))
                .endDate(supplyPlanMapper.parseDate(dto.getEndDate()))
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
                .status(supplyPlan.getStatus() != null ? supplyPlan.getStatus().name() : "PENDING")
                .statusDescription(supplyPlan.getStatus() != null ? supplyPlan.getStatus().getDescription() : "Pendiente")
                .totalBudget(supplyPlan.getTotalBudget() != null ? supplyPlan.getTotalBudget() : BigDecimal.ZERO)
                .availableBudget(supplyPlan.getAvailableBudget() != null ? supplyPlan.getAvailableBudget() : BigDecimal.ZERO)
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
                .startDate(supplyPlanMapper.formatDate(item.getStartDate()))
                .endDate(supplyPlanMapper.formatDate(item.getEndDate()))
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
        private String description;
        private int year;
        private String status;
        private String statusDescription;
        private BigDecimal totalBudget;
        private BigDecimal availableBudget;
    }
}