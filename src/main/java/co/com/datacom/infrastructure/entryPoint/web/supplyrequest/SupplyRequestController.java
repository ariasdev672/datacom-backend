package co.com.datacom.infrastructure.entryPoint.web.supplyrequest;

import co.com.datacom.domain.models.shared.exceptions.BusinessException;
import co.com.datacom.domain.models.supplyrequest.SupplyRequest;
import co.com.datacom.domain.usecase.supplyrequest.*;
import co.com.datacom.infrastructure.entryPoint.web.supplyrequest.dto.ApprovalRequestDTO;
import co.com.datacom.infrastructure.entryPoint.web.supplyrequest.dto.OrderNameUpdateRequest;
import co.com.datacom.infrastructure.entryPoint.web.supplyrequest.dto.ReturnRequestDTO;
import co.com.datacom.infrastructure.entryPoint.web.supplyrequest.dto.SupplyRequestDTO;
import co.com.datacom.infrastructure.entryPoint.web.supplyrequest.mapper.SupplyWebMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controller API Restful para gestionar la solicitud de abastecimiento
 */
@RestController
@RequestMapping("/api/v1/solicitudes-plan-abastecimiento")
@RequiredArgsConstructor
@Slf4j
public class SupplyRequestController {

    private final CreateSupplyRequestUseCase createSupplyRequestUseCase;
    private final GetAllSupplyRequestsUseCase getAllSupplyRequestsUseCase;
    private final GetSupplyRequestByIdUseCase getSupplyRequestByIdUseCase;
    private final UpdateSupplyRequestStatusUseCase updateSupplyRequestStatusUseCase;
    private final UpdateSupplyRequestUseCase updateSupplyRequestUseCase;
    private final UpdateSupplyRequestOrderNameUseCase updateSupplyRequestOrderNameUseCase;
    private final DeleteSupplyRequestUseCase deleteSupplyRequestUseCase;
    private final SupplyWebMapper mapper;

    /**
     * Crear una nueva solicitud de abastecimiento
     */
    @PostMapping
    public ResponseEntity<SupplyRequestDTO> createSupplyRequest(@RequestBody SupplyRequestDTO requestDTO) {
        try {
            log.info("Recibida petición para crear nueva Solicitud de Abastecimiento: {}", requestDTO.getSubdireccion());
            
            // 1. Mapear DTO -> Dominio
            SupplyRequest domainCommand = mapper.toDomain(requestDTO);
            
            // 2. Ejecutar Caso de Uso (Lógica limpia)
            SupplyRequest savedDomain = createSupplyRequestUseCase.execute(domainCommand);
            
            // 3. Mapear Dominio -> DTO de respuesta
            SupplyRequestDTO responseDTO = mapper.toDTO(savedDomain);
            
            log.info("Solicitud creada exitosamente con ID: {}", responseDTO.getId());
            return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
            
        } catch (BusinessException e) {
            log.error("Excepción de negocio al crear solicitud: {}", e.getMessage());
            throw e;
        } catch (Exception e) {
            log.error("Error inesperado al crear solicitud de abastecimiento", e);
            throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<SupplyRequestDTO> getSupplyRequestById(@PathVariable String id) {
        try {
            log.info("Recibida petición para obtener solicitud de abastecimiento: {}", id);
            return getSupplyRequestByIdUseCase.execute(id)
                    .map(mapper::toDTO)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (BusinessException e) {
            log.error("Excepción de negocio al obtener solicitud: {}", e.getMessage());
            throw e;
        } catch (Exception e) {
            log.error("Error inesperado al obtener solicitud de abastecimiento: {}", id, e);
            throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
        }
    }

    @GetMapping
    public ResponseEntity<java.util.List<SupplyRequestDTO>> getAllSupplyRequests() {
        try {
            log.info("Recibida petición para listar Solicitudes de Abastecimiento");
            java.util.List<SupplyRequest> requests = getAllSupplyRequestsUseCase.execute();
            java.util.List<SupplyRequestDTO> dtos = requests.stream()
                    .map(mapper::toDTO)
                    .collect(java.util.stream.Collectors.toList());
            return ResponseEntity.ok(dtos);
        } catch (Exception e) {
            log.error("Error inesperado al listar solicitudes", e);
            throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
        }
    }

    /**
     * Actualizar una solicitud de abastecimiento completa
     */
    @PatchMapping("/{id}/nombre-orden")
    public ResponseEntity<SupplyRequestDTO> updateOrderName(
            @PathVariable String id,
            @Valid @RequestBody OrderNameUpdateRequest request) {
        try {
            log.info("Actualizando nombre de orden para solicitud: {}", id);
            SupplyRequest updated = updateSupplyRequestOrderNameUseCase.execute(
                    id,
                    request.getNombreOrden()
            );
            return ResponseEntity.ok(mapper.toDTO(updated));
        } catch (BusinessException e) {
            log.error("Excepción de negocio al actualizar nombre de orden: {}", e.getMessage());
            throw e;
        } catch (Exception e) {
            log.error("Error inesperado al actualizar nombre de orden", e);
            throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<SupplyRequestDTO> update(@PathVariable String id, @RequestBody SupplyRequestDTO requestDTO) {
        try {
            log.info("Actualizando solicitud de abastecimiento: {}", id);
            SupplyRequest domainCommand = mapper.toDomain(requestDTO);
            SupplyRequest updated = updateSupplyRequestUseCase.execute(id, domainCommand);
            return ResponseEntity.ok(mapper.toDTO(updated));
        } catch (BusinessException e) {
            log.error("Excepción de negocio al actualizar solicitud: {}", e.getMessage());
            throw e;
        } catch (Exception e) {
            log.error("Error inesperado al actualizar solicitud", e);
            throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
        }
    }

    @PutMapping("/{id}/aprobar")
    public ResponseEntity<SupplyRequestDTO> approve(@PathVariable String id, @RequestBody ApprovalRequestDTO approvalRequest) {
        try {
            log.info("Aprobando solicitud: {} con encargados: {}", id, approvalRequest.getEncargados());
            SupplyRequest updated = updateSupplyRequestStatusUseCase.execute(id, "ACEPTADO", approvalRequest.getEncargados());
            return ResponseEntity.ok(mapper.toDTO(updated));
        } catch (BusinessException e) {
            log.error("Excepción de negocio al aprobar solicitud: {}", e.getMessage());
            throw e;
        } catch (Exception e) {
            log.error("Error inesperado al aprobar solicitud: {}", e.getMessage(), e);
            throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
        }
    }

    @PutMapping("/{id}/rechazar")
    public ResponseEntity<SupplyRequestDTO> reject(@PathVariable String id) {
        try {
            log.info("Rechazando solicitud: {}", id);
            SupplyRequest updated = updateSupplyRequestStatusUseCase.execute(id, "RECHAZADO", null);
            return ResponseEntity.ok(mapper.toDTO(updated));
        } catch (BusinessException e) {
            log.error("Excepción de negocio al rechazar solicitud: {}", e.getMessage());
            throw e;
        } catch (Exception e) {
            log.error("Error inesperado al rechazar solicitud: {}", e.getMessage(), e);
            throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
        }
    }

    @PutMapping("/{id}/devolver")
    public ResponseEntity<SupplyRequestDTO> devolver(@PathVariable String id, @RequestBody ReturnRequestDTO returnRequest) {
        try {
            log.info("Devolviendo solicitud: {} con nota: {}", id, returnRequest.getNota());
            SupplyRequest updated = updateSupplyRequestStatusUseCase.executeReturn(id, returnRequest.getNota());
            return ResponseEntity.ok(mapper.toDTO(updated));
        } catch (BusinessException e) {
            log.error("Excepción de negocio al devolver solicitud: {}", e.getMessage());
            throw e;
        } catch (Exception e) {
            log.error("Error inesperado al devolver solicitud: {}", e.getMessage(), e);
            throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        log.info("Eliminando solicitud: {}", id);
        deleteSupplyRequestUseCase.execute(id);
        return ResponseEntity.noContent().build();
    }
}
