package co.com.datacom.infrastructure.entryPoint.web.supplyorder;

import co.com.datacom.domain.usecase.supplyorder.ReactivateSupplyOrderUseCase;
import co.com.datacom.infrastructure.entryPoint.web.config.ResponseWriter;
import co.com.datacom.infrastructure.entryPoint.web.config.dto.ResponseDTO;
import co.com.datacom.infrastructure.entryPoint.web.supplyorder.dto.SupplyOrderReactivationRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.Collections;

@Slf4j
@RestController
@RequestMapping("/api/supply-order")
@RequiredArgsConstructor
public class ReactivateSupplyOrderController {
    private final ReactivateSupplyOrderUseCase reactivateSupplyOrderUseCase;
    private final ResponseWriter writer;

    @PostMapping(value = "/reactivate/{orderId}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDTO<String>> reactivate(
            @PathVariable("orderId") String orderId,
            @Valid @RequestBody SupplyOrderReactivationRequest request) {
        try {
            reactivateSupplyOrderUseCase.execute(orderId, request.getApproverId(), request.getReactivatedByUserId(),
                    request.getNote());
            return writer.http200("Orden reactivada correctamente", "OK");
        } catch (IllegalArgumentException e) {
            log.error("Error de validación al reactivar supply order: {}", e.getMessage());
            ResponseDTO<String> errorResponse = ResponseDTO.<String>builder()
                    .id(LocalDateTime.now().toString())
                    .status(HttpStatus.BAD_REQUEST.value())
                    .message(e.getMessage())
                    .errors(Collections.emptyList())
                    .build();
            return ResponseEntity.badRequest().body(errorResponse);
        } catch (IllegalStateException e) {
            log.error("Error de estado al reactivar supply order: {}", e.getMessage());
            ResponseDTO<String> errorResponse = ResponseDTO.<String>builder()
                    .id(LocalDateTime.now().toString())
                    .status(HttpStatus.BAD_REQUEST.value())
                    .message(e.getMessage())
                    .errors(Collections.emptyList())
                    .build();
            return ResponseEntity.badRequest().body(errorResponse);
        } catch (Exception e) {
            log.error("Error interno al reactivar supply order: {}", e.getMessage());
            ResponseDTO<String> errorResponse = ResponseDTO.<String>builder()
                    .id(LocalDateTime.now().toString())
                    .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                    .message("Error interno del servidor")
                    .errors(Collections.emptyList())
                    .build();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }
}
