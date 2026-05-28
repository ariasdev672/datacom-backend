package co.com.datacom.infrastructure.entryPoint.web.purchaseorder;

import co.com.datacom.domain.usecase.purchaseorder.ClosePurchaseOrderUseCase;
import co.com.datacom.infrastructure.entryPoint.web.config.ResponseWriter;
import co.com.datacom.infrastructure.entryPoint.web.config.dto.ResponseDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/purchase-order")
public class ClosePurchaseOrderController {

    private final ClosePurchaseOrderUseCase closePurchaseOrderUseCase;
    private final ResponseWriter writer;

    @PostMapping(value = "/{id}/close", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDTO<String>> close(@PathVariable("id") String id) {
        log.info("[Controller] Cerrar OC: {}", id);
        closePurchaseOrderUseCase.execute(id);
        return writer.http200("Orden de Compra cerrada", "OK");
    }
}
