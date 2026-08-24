package co.com.datacom.infrastructure.entryPoint.web.suppliercomparison;

import co.com.datacom.domain.usecase.suppliercomparison.CreateSupplierComparisonUseCase;
import co.com.datacom.domain.usecase.suppliercomparison.DeleteSupplierComparisonUseCase;
import co.com.datacom.domain.usecase.suppliercomparison.GetAllSupplierComparisonsUseCase;
import co.com.datacom.domain.usecase.suppliercomparison.GetSupplierComparisonByIdUseCase;
import co.com.datacom.domain.usecase.suppliercomparison.UpdateSupplierComparisonUseCase;
import co.com.datacom.infrastructure.entryPoint.web.config.ResponseWriter;
import co.com.datacom.infrastructure.entryPoint.web.config.dto.ResponseDTO;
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
import java.util.Map;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/supplier-comparisons")
public class SupplierComparisonController {

    private final CreateSupplierComparisonUseCase createSupplierComparisonUseCase;
    private final GetAllSupplierComparisonsUseCase getAllSupplierComparisonsUseCase;
    private final GetSupplierComparisonByIdUseCase getSupplierComparisonByIdUseCase;
    private final UpdateSupplierComparisonUseCase updateSupplierComparisonUseCase;
    private final DeleteSupplierComparisonUseCase deleteSupplierComparisonUseCase;
    private final ResponseWriter writer;

    @GetMapping(value = { "", "/" }, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDTO<List<Map<String, Object>>>> list() {
        log.info("[Controller] Listar comparaciones de proveedores");
        return writer.http200("Comparaciones de proveedores", getAllSupplierComparisonsUseCase.execute());
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDTO<Map<String, Object>>> getById(@PathVariable String id) {
        log.info("[Controller] Obtener comparación de proveedores id={}", id);
        return writer.http200("Comparación de proveedores", getSupplierComparisonByIdUseCase.execute(id));
    }

    @PostMapping(value = { "", "/" }, consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDTO<Map<String, Object>>> create(@RequestBody Map<String, Object> request) {
        log.info("[Controller] Crear comparación de proveedores");
        return writer.http200("Comparación registrada", createSupplierComparisonUseCase.execute(request));
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDTO<Map<String, Object>>> update(
            @PathVariable String id,
            @RequestBody Map<String, Object> request) {
        log.info("[Controller] Actualizar comparación de proveedores id={}", id);
        return writer.http200("Comparación actualizada", updateSupplierComparisonUseCase.execute(id, request));
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<ResponseDTO<String>> delete(@PathVariable String id) {
        log.info("[Controller] Eliminar comparación de proveedores id={}", id);
        deleteSupplierComparisonUseCase.execute(id);
        return writer.http200("Comparación eliminada", id);
    }
}
