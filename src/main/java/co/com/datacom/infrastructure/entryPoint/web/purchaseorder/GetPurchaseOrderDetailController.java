package co.com.datacom.infrastructure.entryPoint.web.purchaseorder;

import co.com.datacom.domain.models.purchaseorder.PurchaseOrderDetail;
import co.com.datacom.domain.usecase.purchaseorder.GetPurchaseOrderDetailUseCase;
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
public class GetPurchaseOrderDetailController {

    private final GetPurchaseOrderDetailUseCase useCase;
    private final ResponseWriter writer;

    @GetMapping(value = "/{id}/detail", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDTO<PurchaseOrderDetail>> getDetail(@PathVariable("id") String id) {
        PurchaseOrderDetail result = useCase.execute(id);
        return writer.http200("Detalle de Orden de Compra", result);
    }
}


