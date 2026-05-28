package co.com.datacom.infrastructure.entryPoint.web.supplyorder;

import co.com.datacom.domain.usecase.supplyorder.CreateSupplyOrderUseCase;
import co.com.datacom.domain.usecase.supplyorder.ManageSupplyOrderUseCase;
import co.com.datacom.infrastructure.entryPoint.web.config.dto.Response;
import co.com.datacom.infrastructure.entryPoint.web.supplyorder.dto.SupplyOrderRequest;
import co.com.datacom.infrastructure.entryPoint.web.supplyorder.mapper.SupplyOrderRequestMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@Slf4j
@RestController
@RequiredArgsConstructor
public class CreateSupplyOrderController {

    private final CreateSupplyOrderUseCase createSupplyOrderUseCase;

    @PostMapping(value = "/api/supply-order/", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Response<String>> createSupplyOrder(
            @Valid @RequestBody SupplyOrderRequest request) throws Exception {
        log.info("[Controller] Solicitud recibida: {}", request.getId());
        createSupplyOrderUseCase.execute(SupplyOrderRequestMapper.toEntity(request));
        return ResponseEntity.ok(
                Response.<String>builder()
                        .timeStamp(LocalDateTime.now())
                        .message("Solicitud procesada con éxito!")
                        .status(HttpStatus.OK)
                        .statusCode(HttpStatus.OK.value())
                        .build());
    }
}
