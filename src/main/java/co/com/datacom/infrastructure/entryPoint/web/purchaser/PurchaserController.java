package co.com.datacom.infrastructure.entryPoint.web.purchaser;

import co.com.datacom.domain.usecase.purchaser.*;
import co.com.datacom.infrastructure.entryPoint.web.config.ResponseWriter;
import co.com.datacom.infrastructure.entryPoint.web.config.dto.ResponseDTO;
import co.com.datacom.infrastructure.entryPoint.web.purchaser.dto.PurchaserRequest;
import co.com.datacom.infrastructure.entryPoint.web.purchaser.dto.PurchaserResponse;
import co.com.datacom.infrastructure.entryPoint.web.purchaser.mapper.PurchaserDTOMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/purchasers")
public class PurchaserController {

    private final CreatePurchaserUseCase createPurchaserUseCase;
    private final UpdatePurchaserUseCase updatePurchaserUseCase;
    private final GetPurchaserByIdUseCase getPurchaserByIdUseCase;
    private final GetPurchasersUseCase getPurchasersUseCase;
    private final DeletePurchaserUseCase deletePurchaserUseCase;
    private final ResponseWriter writer;

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ResponseDTO<PurchaserResponse>> create(
            @Valid @RequestBody PurchaserRequest request,
            Authentication authentication) {
        log.info("Creando comprador solicitado por usuario autenticado: {}", authentication.getName());
        var saved = createPurchaserUseCase.execute(PurchaserDTOMapper.toDomain(request));
        return writer.http200("Comprador creado", PurchaserDTOMapper.toResponse(saved));
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDTO<PurchaserResponse>> update(@PathVariable String id,
            @Valid @RequestBody PurchaserRequest request) {
        var updated = updatePurchaserUseCase.execute(
                PurchaserDTOMapper.toDomain(request.toBuilder().id(id).build()));
        return writer.http200("Comprador actualizado", PurchaserDTOMapper.toResponse(updated));
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDTO<PurchaserResponse>> getById(@PathVariable String id) {
        var purchaser = getPurchaserByIdUseCase.execute(id);
        return writer.http200("Comprador", PurchaserDTOMapper.toResponse(purchaser));
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDTO<List<PurchaserResponse>>> list() {
        var list = getPurchasersUseCase.execute().stream()
                .map(PurchaserDTOMapper::toResponse)
                .toList();
        return writer.http200("Compradores", list);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<ResponseDTO<String>> delete(@PathVariable String id) {
        deletePurchaserUseCase.execute(id);
        return writer.http200("Comprador eliminado", id);
    }
}
