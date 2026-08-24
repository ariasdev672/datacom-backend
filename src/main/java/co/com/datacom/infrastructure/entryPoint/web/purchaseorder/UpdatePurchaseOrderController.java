package co.com.datacom.infrastructure.entryPoint.web.purchaseorder;

import co.com.datacom.domain.models.purchaseorder.PurchaseOrder;
import co.com.datacom.domain.usecase.purchaseorder.UpdatePurchaseOrderUseCase;
import co.com.datacom.infrastructure.entryPoint.web.config.ResponseWriter;
import co.com.datacom.infrastructure.entryPoint.web.config.dto.ResponseDTO;
import co.com.datacom.infrastructure.entryPoint.web.supplyorder.mapper.SupplyOrderDetailDTOMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/purchase-order")
public class UpdatePurchaseOrderController {

    private final UpdatePurchaseOrderUseCase updatePurchaseOrderUseCase;
    private final ResponseWriter writer;

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDTO<PurchaseOrder>> update(
            @PathVariable("id") String id,
            @Valid @RequestBody UpdatePurchaseOrderRequest request) {
        log.info("[Controller] Actualizar OCS id={}", id);
        PurchaseOrder result = updatePurchaseOrderUseCase.execute(
                id,
                request.getAssignedToUserId(),
                request.getSupplierId(),
                request.getStatus(),
                request.getQuotationNumber(),
                request.getPaymentTerms(),
                request.getAgreedDeliveryDate(),
                request.getItems() == null ? null
                        : request.getItems().stream().map(SupplyOrderDetailDTOMapper::toEntity).toList());
        return writer.http200("Orden de Compra actualizada", result);
    }
}
