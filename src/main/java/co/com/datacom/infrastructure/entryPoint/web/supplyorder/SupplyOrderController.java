package co.com.datacom.infrastructure.entryPoint.web.supplyorder;

import co.com.datacom.domain.models.supplyorder.SupplyOrder;
import co.com.datacom.domain.usecase.supplyorder.ApproveSupplyOrderUseCase;
import co.com.datacom.domain.usecase.supplyorder.AssignSupplyOrderUseCase;
import co.com.datacom.domain.usecase.supplyorder.RejectAssignedSupplyOrderUseCase;
import co.com.datacom.domain.usecase.supplyorder.UpdateSupplierForSupplyOrderUseCase;
import co.com.datacom.domain.usecase.supplyorder.MarkOrderReceivedUseCase;
import co.com.datacom.domain.usecase.supplyorder.RecordSatisfactionReceiptUseCase;
import co.com.datacom.domain.usecase.supplyorder.ManageSupplyOrderUseCase;
import co.com.datacom.domain.usecase.supplyorder.GetSupplyOrdersByOwnerUseCase;
import co.com.datacom.domain.usecase.supplyorder.GetSupplyOrdersForApprovalUseCase;
import co.com.datacom.domain.usecase.supplyorder.GetSupplyOrderByIdUseCase;
import co.com.datacom.domain.usecase.supplyorder.RejectSupplyOrderUseCase;
import co.com.datacom.domain.usecase.supplyorder.GetFullyApprovedSupplyOrdersUseCase;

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
    private final ManageSupplyOrderUseCase manageSupplyOrderUseCase;
    private final GetSupplyOrdersByOwnerUseCase getSupplyOrdersByOwnerUseCase;
    private final GetSupplyOrdersForApprovalUseCase getSupplyOrdersForApprovalUseCase;
    private final GetSupplyOrderByIdUseCase getSupplyOrderByIdUseCase;
    private final ApproveSupplyOrderUseCase approveSupplyOrderUseCase;
    private final RejectSupplyOrderUseCase rejectSupplyOrderUseCase;
    private final ResponseWriter writer;
    private final AssignSupplyOrderUseCase assignSupplyOrderUseCase;
    private final RejectAssignedSupplyOrderUseCase rejectAssignedSupplyOrderUseCase;
    private final UpdateSupplierForSupplyOrderUseCase updateSupplierForSupplyOrderUseCase;
    private final MarkOrderReceivedUseCase markOrderReceivedUseCase;
    private final RecordSatisfactionReceiptUseCase recordSatisfactionReceiptUseCase;
    private final GetFullyApprovedSupplyOrdersUseCase getFullyApprovedSupplyOrdersUseCase;
    private final SupplyOrderExcelExportService supplyOrderExcelExportService;

    @PostMapping(value = "/", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Response<String>> createSupplyOrder(
            @Valid @RequestBody SupplyOrderRequest request) {
        log.info("Solicitud recibida: {}", request.getId());
        manageSupplyOrderUseCase.manage(SupplyOrderRequestMapper.toEntity(request));
        return ResponseEntity.ok(
                Response.<String>builder()
                        .timeStamp(LocalDateTime.now())
                        .message("Solicitud procesada con éxito!")
                        .status(HttpStatus.OK)
                        .statusCode(HttpStatus.OK.value())
                        .build());
    }

    @PutMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Response<String>> manageSupplyOrder(
            @Valid @RequestBody SupplyOrderRequest request,
            @PathVariable("id") String id) {
        log.info("Solicitud recibida: {}", request.getId());
        manageSupplyOrderUseCase.manage(SupplyOrderRequestMapper.toEntity(request));
        return ResponseEntity.ok(
                Response.<String>builder()
                        .timeStamp(LocalDateTime.now())
                        .message("Solicitud procesada con éxito!")
                        .status(HttpStatus.OK)
                        .statusCode(HttpStatus.OK.value())
                        .build());
    }

    @GetMapping(value = "/owner/{ownerUserId}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDTO<List<SupplyOrderResponseDTO>>> getSupplyOrdersByOwner(
            @PathVariable("ownerUserId") String ownerUserId) {
        log.info("Consultando solicitudes de abastecimiento para el usuario: {}", ownerUserId);
        List<SupplyOrder> supplyOrders = getSupplyOrdersByOwnerUseCase.execute(ownerUserId);
        List<SupplyOrderResponseDTO> response = SupplyOrderResponseDTOMapper.toDTOList(supplyOrders);

        return writer.http200("Solicitudes de abastecimiento obtenidas exitosamente", response);
    }

    @GetMapping(value = "/{orderId}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDTO<SupplyOrderResponseDTO>> getSupplyOrderById(
            @PathVariable("orderId") String orderId) {
        log.info("Consultando supply order con ID: {}", orderId);

        try {
            SupplyOrder supplyOrder = getSupplyOrderByIdUseCase.execute(orderId);
            SupplyOrderResponseDTO response = SupplyOrderResponseDTOMapper.toDTO(supplyOrder);

            return writer.http200("Solicitud de abastecimiento obtenida exitosamente", response);
        } catch (IllegalArgumentException e) {
            log.error("Error de validación al obtener supply order: {}", e.getMessage());
            ResponseDTO<SupplyOrderResponseDTO> errorResponse = ResponseDTO.<SupplyOrderResponseDTO>builder()
                    .id(LocalDateTime.now().toString())
                    .status(HttpStatus.BAD_REQUEST.value())
                    .message(e.getMessage())
                    .errors(Collections.emptyList())
                    .build();
            return ResponseEntity.badRequest().body(errorResponse);
        } catch (Exception e) {
            log.error("Error interno al obtener supply order: {}", e.getMessage());
            ResponseDTO<SupplyOrderResponseDTO> errorResponse = ResponseDTO.<SupplyOrderResponseDTO>builder()
                    .id(LocalDateTime.now().toString())
                    .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                    .message("Error interno del servidor")
                    .errors(Collections.emptyList())
                    .build();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }

    @GetMapping(value = "/approver/{approverUserId}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDTO<List<SupplyOrderResponseDTO>>> getSupplyOrdersForApproval(
            @PathVariable("approverUserId") String approverUserId) {
        log.info("Consultando solicitudes de abastecimiento pendientes de aprobación para el usuario: {}",
                approverUserId);
        List<SupplyOrder> supplyOrders = getSupplyOrdersForApprovalUseCase.execute(approverUserId);
        List<SupplyOrderResponseDTO> response = SupplyOrderResponseDTOMapper.toDTOList(supplyOrders);

        return writer.http200("Solicitudes de abastecimiento pendientes de aprobación obtenidas exitosamente",
                response);
    }

    @PostMapping(value = "/approve/{orderId}", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDTO<String>> approveSupplyOrder(
            @PathVariable("orderId") String orderId,
            @Valid @RequestBody SupplyOrderApprovalRequest request) {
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
            @Valid @RequestBody SupplyOrderRejectionRequest request) {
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
    public ResponseEntity<ResponseDTO<String>> index() {
        return writer.http200("Endpoint funcional", "Objeto");
    }

    // ===================== Endpoints de abastecimiento =====================
    @PostMapping(value = "/{orderId}/assign", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDTO<String>> assign(@PathVariable String orderId,
            @RequestBody co.com.datacom.infrastructure.entryPoint.web.supplyorder.dto.GenericIdDTO body) {
        assignSupplyOrderUseCase.execute(orderId, body.getId());
        return writer.http200("Orden asignada", "OK");
    }

    @PostMapping(value = "/{orderId}/assignment/reject", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDTO<String>> rejectAssignment(@PathVariable String orderId,
            @RequestBody co.com.datacom.infrastructure.entryPoint.web.supplyorder.dto.RejectionDTO body) {
        rejectAssignedSupplyOrderUseCase.execute(orderId, body.getUserId(), body.getReason());
        return writer.http200("Asignación rechazada", "OK");
    }

    @PutMapping(value = "/{orderId}/supplier", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDTO<String>> updateSupplier(@PathVariable String orderId,
            @RequestBody co.com.datacom.infrastructure.entryPoint.web.supplyorder.dto.UpdateSupplierRequest body) {
        updateSupplierForSupplyOrderUseCase.execute(orderId,
                co.com.datacom.infrastructure.entryPoint.web.supplyorder.mapper.SupplierInfoDTOMapper
                        .toEntity(body.getSupplier()),
                body.getRequesterUserId());
        return writer.http200("Proveedor actualizado", "OK");
    }

    @PostMapping(value = "/{orderId}/received", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDTO<String>> markReceived(@PathVariable String orderId,
            @RequestParam("assigneeUserId") String assigneeUserId) {
        markOrderReceivedUseCase.execute(orderId, assigneeUserId);
        return writer.http200("Recibido marcado", "OK");
    }

    @PostMapping(value = "/{orderId}/receipt", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDTO<String>> recordReceipt(@PathVariable String orderId,
            @RequestBody co.com.datacom.infrastructure.entryPoint.web.supplyorder.dto.RecordReceiptRequest body) {
        recordSatisfactionReceiptUseCase.execute(orderId, body.getOwnerUserId(),
                co.com.datacom.infrastructure.entryPoint.web.supplyorder.mapper.SatisfactionReceiptDTOMapper
                        .toEntity(body.getReceipt()));
        return writer.http200("Recibo de satisfacción registrado", "OK");
    }

    @GetMapping(value = "/approved/all", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDTO<List<SupplyOrderResponseDTO>>> getFullyApproved() {
        List<SupplyOrder> orders = getFullyApprovedSupplyOrdersUseCase.execute();
        List<SupplyOrderResponseDTO> response = SupplyOrderResponseDTOMapper.toDTOList(orders);
        return writer.http200("Órdenes totalmente aprobadas", response);
    }

    @GetMapping(value = "/{orderId}/export", produces = MediaType.APPLICATION_OCTET_STREAM_VALUE)
    public ResponseEntity<byte[]> exportSupplyOrder(@PathVariable("orderId") String orderId) {
        try {
            SupplyOrder order = getSupplyOrderByIdUseCase.execute(orderId);
            byte[] file = supplyOrderExcelExportService.exportToExcel(orderId);

            String fileName = (order.getCode() != null && !order.getCode().isBlank())
                    ? order.getCode() + ".xls"
                    : "OCS-" + order.getId() + ".xls";

            return ResponseEntity.ok()
                    .header("Content-Disposition", "attachment; filename=" + fileName)
                    .contentType(MediaType.APPLICATION_OCTET_STREAM)
                    .body(file);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }
}
