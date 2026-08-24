package co.com.datacom.infrastructure.entryPoint.web.purchaseorder;

import co.com.datacom.domain.usecase.purchaseorder.CreatePurchaseOrderUseCase;
import co.com.datacom.infrastructure.entryPoint.web.config.ResponseWriter;
import co.com.datacom.infrastructure.entryPoint.web.config.dto.ResponseDTO;
import co.com.datacom.infrastructure.entryPoint.web.supplyorder.mapper.SupplyOrderDetailDTOMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/purchase-order")
public class CreatePurchaseOrderController {

    private final CreatePurchaseOrderUseCase createPurchaseOrderUseCase;
    private final ResponseWriter writer;

    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDTO<String>> create(@Valid @RequestBody CreatePurchaseOrderRequest request) {
        try {
            log.info("[Controller] Crear OCS: supplyOrderId={}, assignedToUserId={}", request.getSupplyOrderId(),
                    request.getAssignedToUserId());
            String codeOrId = createPurchaseOrderUseCase.execute(
                    request.getSupplyOrderId(),
                    request.getAssignedToUserId(),
                    request.getCreatedByUserId(),
                    request.getSupplierId(),
                    request.getItems() == null ? java.util.List.of()
                            : request.getItems().stream().map(SupplyOrderDetailDTOMapper::toEntity).toList());
            return writer.http200("Orden de Compra creada", codeOrId);
        } catch (IllegalArgumentException | IllegalStateException e) {
            log.warn("Solicitud inválida al crear orden de compra: {}", e.getMessage());
            return ResponseEntity.badRequest().body(ResponseDTO.<String>builder()
                    .message(e.getMessage())
                    .status(400)
                    .results(null)
                    .errors(java.util.List.of())
                    .build());
        } catch (DataIntegrityViolationException e) {
            String detail = e.getMostSpecificCause() != null
                    ? e.getMostSpecificCause().getMessage()
                    : e.getMessage();
            String message = detail != null && detail.contains("Duplicate entry")
                    ? "Ya existe una orden de compra con el mismo código. Intente nuevamente."
                    : "No fue posible crear la orden de compra por un conflicto de datos.";
            log.warn("Conflicto de integridad al crear orden de compra: {}", detail);
            return ResponseEntity.status(409).body(ResponseDTO.<String>builder()
                    .message(message)
                    .status(409)
                    .results(null)
                    .errors(java.util.List.of())
                    .build());
        } catch (Exception e) {
            log.error("Error inesperado al crear orden de compra", e);
            return ResponseEntity.internalServerError().body(ResponseDTO.<String>builder()
                    .message("No fue posible crear la orden de compra.")
                    .status(500)
                    .results(null)
                    .errors(java.util.List.of())
                    .build());
        }
    }
}
