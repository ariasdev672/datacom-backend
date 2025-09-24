package co.com.datacom.infrastructure.entryPoint.web.purchaseorder;

import co.com.datacom.domain.models.purchaseorder.PurchaseOrder;
import co.com.datacom.domain.usecase.purchaseorder.GetPurchaseOrderByIdUseCase;
import co.com.datacom.infrastructure.entryPoint.web.config.ResponseWriter;
import co.com.datacom.infrastructure.entryPoint.web.config.dto.ResponseDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/purchase-order")
public class GetPurchaseOrderByIdController {

    private final GetPurchaseOrderByIdUseCase useCase;
    private final ResponseWriter writer;

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDTO<PurchaseOrder>> getById(@PathVariable("id") String id) {
        PurchaseOrder result = useCase.execute(id);
        return writer.http200("Orden de Compra", result);
    }
}

