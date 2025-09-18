package co.com.datacom.infrastructure.entryPoint.web.supplyorder;

import co.com.datacom.domain.usecase.supplyorder.RejectSupplyOrderUseCase;
import co.com.datacom.infrastructure.entryPoint.web.config.ResponseWriter;
import co.com.datacom.infrastructure.entryPoint.web.config.dto.Response;
import co.com.datacom.infrastructure.entryPoint.web.config.dto.ResponseDTO;
import co.com.datacom.infrastructure.entryPoint.web.supplyorder.dto.SupplyOrderRejectionRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.Collections;

@Slf4j
@RestController
@RequiredArgsConstructor
public class RejectSupplyOrderController {

    private final RejectSupplyOrderUseCase rejectSupplyOrderUseCase;
    private final ResponseWriter writer;

    @PostMapping(value = "/api/supply-order/reject/{orderId}", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Response<String>> rejectSupplyOrder(
            @PathVariable("orderId") String orderId,
            @Valid @RequestBody SupplyOrderRejectionRequest request) {
        log.info("Solicitud de rechazo recibida: orderId={}, approverId={}", orderId, request.getApproverId());
            rejectSupplyOrderUseCase.execute(orderId, request.getApproverId(), request.getRejectionReason());
        return ResponseEntity.ok(
                Response.<String>builder()
                        .timeStamp(LocalDateTime.now())
                        .message("Solicitud de abastecimiento rechazada!")
                        .status(HttpStatus.OK)
                        .statusCode(HttpStatus.OK.value())
                        .build());

    }
}
