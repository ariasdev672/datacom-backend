package co.com.datacom.infrastructure.entryPoint.web.purchaseorder;

import co.com.datacom.domain.models.purchaseorder.PurchaseOrder;
import co.com.datacom.domain.usecase.purchaseorder.GetAllPurchaseOrdersUseCase;
import co.com.datacom.infrastructure.entryPoint.web.config.ResponseWriter;
import co.com.datacom.infrastructure.entryPoint.web.config.dto.ResponseDTO;
import co.com.datacom.infrastructure.entryPoint.web.purchaseorder.dto.PurchaseOrderSummaryDTO;
import co.com.datacom.infrastructure.entryPoint.web.purchaseorder.mapper.PurchaseOrderWebMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Objects;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/purchase-order")
public class GetAllPurchaseOrdersController {

    private final GetAllPurchaseOrdersUseCase useCase;
    private final ResponseWriter writer;
    private final PurchaseOrderWebMapper mapper;

    @GetMapping(value = "/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDTO<List<PurchaseOrderSummaryDTO>>> getAll() {
        try {
            List<PurchaseOrderSummaryDTO> result = useCase.execute().stream()
                    .map(mapper::toSummaryDTO)
                    .filter(Objects::nonNull)
                    .toList();
            return writer.http200("Listado de Órdenes de Compra", result);
        } catch (Exception e) {
            log.error("Error al listar órdenes de compra", e);
            return writer.http200("Listado de Órdenes de Compra", List.of());
        }
    }
}



