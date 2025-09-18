package co.com.datacom.infrastructure.entryPoint.web.purchaseorder;

import co.com.datacom.domain.usecase.purchaseorder.CreatePurchaseOrderUseCase;
import co.com.datacom.infrastructure.entryPoint.web.config.ResponseWriter;
import co.com.datacom.infrastructure.entryPoint.web.config.dto.ResponseDTO;
import co.com.datacom.infrastructure.entryPoint.web.supplyorder.mapper.SupplierInfoDTOMapper;
import co.com.datacom.infrastructure.entryPoint.web.supplyorder.mapper.SupplyOrderDetailDTOMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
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
        log.info("[Controller] Crear OCS: supplyOrderId={}, assignedToUserId={}", request.getSupplyOrderId(),
                request.getAssignedToUserId());
        String codeOrId = createPurchaseOrderUseCase.execute(
                request.getSupplyOrderId(),
                request.getAssignedToUserId(),
                request.getCreatedByUserId(),
                SupplierInfoDTOMapper.toEntity(request.getSupplier()),
                request.getItems() == null ? java.util.List.of()
                        : request.getItems().stream().map(SupplyOrderDetailDTOMapper::toEntity).toList(),
                request.getQuotationNumber(),
                request.getPaymentTerms());
        return writer.http200("Orden de Compra creada", codeOrId);
    }
}
