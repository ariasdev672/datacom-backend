package co.com.datacom.infrastructure.entryPoint.web.supplier;

import co.com.datacom.domain.usecase.supplier.*;
import co.com.datacom.infrastructure.entryPoint.web.config.ResponseWriter;
import co.com.datacom.infrastructure.entryPoint.web.config.dto.ResponseDTO;
import co.com.datacom.infrastructure.entryPoint.web.supplier.dto.SupplierRequest;
import co.com.datacom.infrastructure.entryPoint.web.supplier.dto.SupplierPageResponse;
import co.com.datacom.infrastructure.entryPoint.web.supplier.dto.SupplierResponse;
import co.com.datacom.infrastructure.entryPoint.web.supplier.mapper.SupplierDTOMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/suppliers")
public class SupplierController {

    private final CreateSupplierUseCase createSupplierUseCase;
    private final UpdateSupplierUseCase updateSupplierUseCase;
    private final GetSupplierByIdUseCase getSupplierByIdUseCase;
    private final GetSuppliersUseCase getSuppliersUseCase;
    private final DeleteSupplierUseCase deleteSupplierUseCase;
    private final SearchSuppliersUseCase searchSuppliersUseCase;
    private final ResponseWriter writer;

    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDTO<SupplierResponse>> create(@Valid @RequestBody SupplierRequest request) {
        var saved = createSupplierUseCase.execute(SupplierDTOMapper.toDomain(request));
        return writer.http200("Proveedor creado", SupplierDTOMapper.toResponse(saved));
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDTO<SupplierResponse>> update(@PathVariable String id,
            @Valid @RequestBody SupplierRequest request) {
        var updated = updateSupplierUseCase.execute(SupplierDTOMapper.toDomain(request.toBuilder().id(id).build()));
        return writer.http200("Proveedor actualizado", SupplierDTOMapper.toResponse(updated));
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDTO<SupplierResponse>> getById(@PathVariable String id) {
        var supplier = getSupplierByIdUseCase.execute(id);
        return writer.http200("Proveedor", SupplierDTOMapper.toResponse(supplier));
    }

    @GetMapping(value = "/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDTO<List<SupplierResponse>>> list() {
        var list = getSuppliersUseCase.execute().stream().map(SupplierDTOMapper::toResponse).toList();
        return writer.http200("Proveedores", list);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<ResponseDTO<String>> delete(@PathVariable String id) {
        deleteSupplierUseCase.execute(id);
        return writer.http200("Proveedor eliminado", id);
    }

    @GetMapping(value = "/search", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDTO<SupplierPageResponse>> search(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String nit,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        var result = searchSuppliersUseCase.execute(name, nit, page, size);
        var body = SupplierPageResponse.builder()
                .items(result.getItems().stream().map(SupplierDTOMapper::toResponse).toList())
                .totalElements(result.getTotalElements())
                .totalPages(result.getTotalPages())
                .page(result.getPage())
                .size(result.getSize())
                .build();
        return writer.http200("Proveedores (paginado)", body);
    }
}
