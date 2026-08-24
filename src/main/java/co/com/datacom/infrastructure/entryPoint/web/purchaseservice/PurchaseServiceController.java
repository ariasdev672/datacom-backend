package co.com.datacom.infrastructure.entryPoint.web.purchaseservice;

import co.com.datacom.domain.usecase.purchaseservice.CreatePurchaseServiceUseCase;
import co.com.datacom.domain.usecase.purchaseservice.DeletePurchaseServiceUseCase;
import co.com.datacom.domain.usecase.purchaseservice.GetPurchaseServiceByIdUseCase;
import co.com.datacom.domain.usecase.purchaseservice.GetPurchaseServicesByIdQuoteUseCase;
import co.com.datacom.domain.usecase.purchaseservice.GetPurchaseServicesUseCase;
import co.com.datacom.domain.usecase.purchaseservice.UpdatePurchaseServiceUseCase;
import co.com.datacom.infrastructure.entryPoint.web.config.ResponseWriter;
import co.com.datacom.infrastructure.entryPoint.web.config.dto.ResponseDTO;
import co.com.datacom.infrastructure.entryPoint.web.purchaseservice.dto.PurchaseServiceRequest;
import co.com.datacom.infrastructure.entryPoint.web.purchaseservice.dto.PurchaseServiceResponse;
import co.com.datacom.infrastructure.entryPoint.web.purchaseservice.mapper.PurchaseServiceDTOMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/purchase-service")
public class PurchaseServiceController {

    private final CreatePurchaseServiceUseCase createPurchaseServiceUseCase;
    private final GetPurchaseServiceByIdUseCase getPurchaseServiceByIdUseCase;
    private final GetPurchaseServicesByIdQuoteUseCase getPurchaseServicesByIdQuoteUseCase;
    private final GetPurchaseServicesUseCase getPurchaseServicesUseCase;
    private final UpdatePurchaseServiceUseCase updatePurchaseServiceUseCase;
    private final DeletePurchaseServiceUseCase deletePurchaseServiceUseCase;
    private final ResponseWriter writer;

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDTO<PurchaseServiceResponse>> create(
            @Valid @RequestBody PurchaseServiceRequest request) {
        log.info("[Controller] Crear purchase-service: purchasers={}, suppliers={}",
                request.getPurchaserIds(), request.getSupplierIds());
        var saved = createPurchaseServiceUseCase.execute(PurchaseServiceDTOMapper.toDomain(request));
        return writer.http200("Orden de compra-servicio creada", PurchaseServiceDTOMapper.toResponse(saved));
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDTO<PurchaseServiceResponse>> getById(@PathVariable String id) {
        var purchaseService = getPurchaseServiceByIdUseCase.execute(id);
        return writer.http200("Orden de compra-servicio", PurchaseServiceDTOMapper.toResponse(purchaseService));
    }

    @GetMapping(value = "/quote/{idQuote}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDTO<List<PurchaseServiceResponse>>> getByIdQuote(@PathVariable String idQuote) {
        log.info("[Controller] Buscar purchase-service por id_quote={}", idQuote);
        List<PurchaseServiceResponse> result = getPurchaseServicesByIdQuoteUseCase.execute(idQuote).stream()
                .map(PurchaseServiceDTOMapper::toResponse)
                .toList();
        return writer.http200("Órdenes de compra-servicio por cotización", result);
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDTO<List<PurchaseServiceResponse>>> list() {
        List<PurchaseServiceResponse> result = getPurchaseServicesUseCase.execute().stream()
                .map(PurchaseServiceDTOMapper::toResponse)
                .toList();
        return writer.http200("Listado de órdenes de compra-servicio", result);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDTO<PurchaseServiceResponse>> update(
            @PathVariable String id,
            @Valid @RequestBody PurchaseServiceRequest request) {
        log.info("[Controller] Actualizar purchase-service id={}", id);
        var updated = updatePurchaseServiceUseCase.execute(
                PurchaseServiceDTOMapper.toDomain(request.toBuilder().id(id).build()));
        return writer.http200("Orden de compra-servicio actualizada", PurchaseServiceDTOMapper.toResponse(updated));
    }

    @DeleteMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDTO<String>> delete(@PathVariable String id) {
        log.info("[Controller] Eliminar purchase-service id={}", id);
        deletePurchaseServiceUseCase.execute(id);
        return writer.http200("Orden de compra-servicio eliminada", id);
    }
}
