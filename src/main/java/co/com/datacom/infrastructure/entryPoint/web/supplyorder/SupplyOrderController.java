package co.com.datacom.infrastructure.entryPoint.web.supplyorder;

import co.com.datacom.domain.models.supplyorder.SupplyOrder;
import co.com.datacom.domain.usecase.supplyorder.ApproveSupplyOrderUseCase;
import co.com.datacom.domain.usecase.supplyorder.CreateSupplyOrderUseCase;
import co.com.datacom.domain.usecase.supplyorder.GetSupplyOrdersByOwnerUseCase;
import co.com.datacom.domain.usecase.supplyorder.GetSupplyOrdersForApprovalUseCase;
import co.com.datacom.domain.usecase.supplyorder.RejectSupplyOrderUseCase;
import co.com.datacom.infrastructure.entryPoint.web.config.ResponseWriter;
import co.com.datacom.infrastructure.entryPoint.web.config.dto.Response;
import co.com.datacom.infrastructure.entryPoint.web.config.dto.ResponseDTO;
import co.com.datacom.infrastructure.entryPoint.web.supplyorder.dto.SupplyOrderApprovalRequest;
import co.com.datacom.infrastructure.entryPoint.web.supplyorder.dto.SupplyOrderRejectionRequest;
import co.com.datacom.infrastructure.entryPoint.web.supplyorder.dto.SupplyOrderRequest;
import co.com.datacom.infrastructure.entryPoint.web.supplyorder.dto.SupplyOrderResponseDTO;
import co.com.datacom.infrastructure.entryPoint.web.supplyorder.mapper.SupplyOrderRequestMapper;
import co.com.datacom.infrastructure.entryPoint.web.supplyorder.mapper.SupplyOrderResponseDTOMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/supply-order")
@RequiredArgsConstructor
public class SupplyOrderController {
    private final CreateSupplyOrderUseCase createSupplyOrderUseCase;
    private final GetSupplyOrdersByOwnerUseCase getSupplyOrdersByOwnerUseCase;
    private final GetSupplyOrdersForApprovalUseCase getSupplyOrdersForApprovalUseCase;
    private final ApproveSupplyOrderUseCase approveSupplyOrderUseCase;
    private final RejectSupplyOrderUseCase rejectSupplyOrderUseCase;
    private final ResponseWriter writer;

    @PutMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Response> createNew(
            @Valid
            @RequestBody SupplyOrderRequest request,
            @PathVariable("id") String id
    ){
        log.info("Solicitud recibida: {}", request.getId());
        createSupplyOrderUseCase.create(SupplyOrderRequestMapper.toEntity(request));
        return ResponseEntity.ok(
                Response.<String>builder()
                        .timeStamp(LocalDateTime.now())
                        .message("Solicitud registrada con éxito!")
                        .status(HttpStatus.OK)
                        .statusCode(HttpStatus.OK.value())
                        .build()
        );
    }

    @GetMapping(value = "/owner/{ownerUserId}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDTO<List<SupplyOrderResponseDTO>>> getSupplyOrdersByOwner(
            @PathVariable("ownerUserId") String ownerUserId
    ){
        log.info("Consultando solicitudes de abastecimiento para el usuario: {}", ownerUserId);
        List<SupplyOrder> supplyOrders = getSupplyOrdersByOwnerUseCase.execute(ownerUserId);
        List<SupplyOrderResponseDTO> response = SupplyOrderResponseDTOMapper.toDTOList(supplyOrders);
        
        return writer.http200("Solicitudes de abastecimiento obtenidas exitosamente", response);
    }

    @GetMapping(value = "/approver/{approverUserId}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDTO<List<SupplyOrderResponseDTO>>> getSupplyOrdersForApproval(
            @PathVariable("approverUserId") String approverUserId
    ){
        log.info("Consultando solicitudes de abastecimiento pendientes de aprobación para el usuario: {}", approverUserId);
        List<SupplyOrder> supplyOrders = getSupplyOrdersForApprovalUseCase.execute(approverUserId);
        List<SupplyOrderResponseDTO> response = SupplyOrderResponseDTOMapper.toDTOList(supplyOrders);
        
        return writer.http200("Solicitudes de abastecimiento pendientes de aprobación obtenidas exitosamente", response);
    }

    @PostMapping(value = "/approve/{orderId}", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDTO<String>> approveSupplyOrder(
            @PathVariable("orderId") String orderId,
            @Valid @RequestBody SupplyOrderApprovalRequest request
    ){
        log.info("Solicitud de aprobación recibida: orderId={}, approverId={}", orderId, request.getApproverId());
        
        try {
            approveSupplyOrderUseCase.execute(orderId, request.getApproverId());
            return writer.http200("Solicitud de abastecimiento aprobada exitosamente", "Aprobación completada");
        } catch (IllegalArgumentException e) {
            log.error("Error de validación al aprobar supply order: {}", e.getMessage());
            ResponseDTO<String> errorResponse = ResponseDTO.<String>builder()
                    .id(LocalDateTime.now().toString())
                    .status(HttpStatus.BAD_REQUEST.value())
                    .message(e.getMessage())
                    .errors(Collections.emptyList())
                    .build();
            return ResponseEntity.badRequest().body(errorResponse);
        } catch (IllegalStateException e) {
            log.error("Error de estado al aprobar supply order: {}", e.getMessage());
            ResponseDTO<String> errorResponse = ResponseDTO.<String>builder()
                    .id(LocalDateTime.now().toString())
                    .status(HttpStatus.BAD_REQUEST.value())
                    .message(e.getMessage())
                    .errors(Collections.emptyList())
                    .build();
            return ResponseEntity.badRequest().body(errorResponse);
        } catch (Exception e) {
            log.error("Error interno al aprobar supply order: {}", e.getMessage());
            ResponseDTO<String> errorResponse = ResponseDTO.<String>builder()
                    .id(LocalDateTime.now().toString())
                    .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                    .message("Error interno del servidor")
                    .errors(Collections.emptyList())
                    .build();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }

    @PostMapping(value = "/reject/{orderId}", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDTO<String>> rejectSupplyOrder(
            @PathVariable("orderId") String orderId,
            @Valid @RequestBody SupplyOrderRejectionRequest request
    ){
        log.info("Solicitud de rechazo recibida: orderId={}, approverId={}", orderId, request.getApproverId());
        
        try {
            rejectSupplyOrderUseCase.execute(orderId, request.getApproverId(), request.getRejectionReason());
            return writer.http200("Solicitud de abastecimiento rechazada exitosamente", "Rechazo completado");
        } catch (IllegalArgumentException e) {
            log.error("Error de validación al rechazar supply order: {}", e.getMessage());
            ResponseDTO<String> errorResponse = ResponseDTO.<String>builder()
                    .id(LocalDateTime.now().toString())
                    .status(HttpStatus.BAD_REQUEST.value())
                    .message(e.getMessage())
                    .errors(Collections.emptyList())
                    .build();
            return ResponseEntity.badRequest().body(errorResponse);
        } catch (IllegalStateException e) {
            log.error("Error de estado al rechazar supply order: {}", e.getMessage());
            ResponseDTO<String> errorResponse = ResponseDTO.<String>builder()
                    .id(LocalDateTime.now().toString())
                    .status(HttpStatus.BAD_REQUEST.value())
                    .message(e.getMessage())
                    .errors(Collections.emptyList())
                    .build();
            return ResponseEntity.badRequest().body(errorResponse);
        } catch (Exception e) {
            log.error("Error interno al rechazar supply order: {}", e.getMessage());
            ResponseDTO<String> errorResponse = ResponseDTO.<String>builder()
                    .id(LocalDateTime.now().toString())
                    .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                    .message("Error interno del servidor")
                    .errors(Collections.emptyList())
                    .build();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }

    @GetMapping(value = "/")
    public ResponseEntity<ResponseDTO<String>> index(){        
        return writer.http200("Endpoint funcional", "Objeto");
    }
}
