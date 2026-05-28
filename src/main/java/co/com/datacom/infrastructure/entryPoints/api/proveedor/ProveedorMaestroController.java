package co.com.datacom.infrastructure.entryPoints.api.proveedor;

import co.com.datacom.domain.models.proveedor.ProveedorMaestro;
import co.com.datacom.domain.models.proveedor.enums.EstadoProveedor;
import co.com.datacom.domain.usecase.proveedor.ProveedorMaestroUseCase;
import co.com.datacom.infrastructure.entryPoints.api.proveedor.dto.CreateProveedorMaestroDto;
import co.com.datacom.infrastructure.entryPoints.api.proveedor.dto.ProveedorMaestroDtoMapper;
import co.com.datacom.infrastructure.entryPoints.api.proveedor.dto.ProveedorMaestroResponseDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/proveedores")
@RequiredArgsConstructor
public class ProveedorMaestroController {

    private final ProveedorMaestroUseCase useCase;

    @PostMapping
    public ResponseEntity<ProveedorMaestroResponseDto> create(@Valid @RequestBody CreateProveedorMaestroDto dto) {
        ProveedorMaestro domain = ProveedorMaestroDtoMapper.toDomain(dto);
        ProveedorMaestro created = useCase.create(domain);
        return ResponseEntity.status(HttpStatus.CREATED).body(ProveedorMaestroDtoMapper.toDto(created));
    }

    @GetMapping
    public ResponseEntity<List<ProveedorMaestroResponseDto>> getAll(
            @RequestParam(required = false) String estado,
            @RequestParam(required = false) String tipo,
            @RequestParam(required = false) String q) {
        List<ProveedorMaestro> list = useCase.getAll(estado, tipo, q);
        List<ProveedorMaestroResponseDto> dtos = list.stream()
                .map(ProveedorMaestroDtoMapper::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProveedorMaestroResponseDto> getById(@PathVariable String id) {
        ProveedorMaestro found = useCase.getById(id);
        return ResponseEntity.ok(ProveedorMaestroDtoMapper.toDto(found));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ProveedorMaestroResponseDto> update(
            @PathVariable String id,
            @RequestBody CreateProveedorMaestroDto dto) {
        ProveedorMaestro input = ProveedorMaestroDtoMapper.toDomain(dto);
        ProveedorMaestro updated = useCase.update(id, input);
        return ResponseEntity.ok(ProveedorMaestroDtoMapper.toDto(updated));
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<ProveedorMaestroResponseDto> cambiarEstado(
            @PathVariable String id,
            @RequestParam(required = false) EstadoProveedor estado) {
        ProveedorMaestro updated;
        if (estado != null) {
            updated = useCase.changeEstado(id, estado);
        } else {
            updated = useCase.toggleEstado(id);
        }
        return ResponseEntity.ok(ProveedorMaestroDtoMapper.toDto(updated));
    }

    // ---------- Error Handlers ----------

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidation(MethodArgumentNotValidException ex) {
        Map<String, Object> errorBody = new HashMap<>();
        Map<String, Object> innerError = new HashMap<>();
        innerError.put("code", "VALIDATION_FAILED");
        innerError.put("message", "Existen errores de validación en la petición");
        List<Map<String, String>> fieldErrors = ex.getBindingResult().getAllErrors().stream().map(error -> {
            Map<String, String> fe = new HashMap<>();
            fe.put("field", ((FieldError) error).getField());
            fe.put("message", error.getDefaultMessage());
            return fe;
        }).collect(Collectors.toList());
        innerError.put("fieldErrors", fieldErrors);
        errorBody.put("error", innerError);
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(errorBody);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, Object>> handleIllegalArgument(IllegalArgumentException ex) {
        Map<String, Object> errorBody = new HashMap<>();
        Map<String, Object> innerError = new HashMap<>();
        boolean isConflict = ex.getMessage().contains("ya existe");
        HttpStatus status = isConflict ? HttpStatus.CONFLICT : HttpStatus.NOT_FOUND;
        innerError.put("code", isConflict ? "CONFLICT" : "NOT_FOUND");
        innerError.put("message", ex.getMessage());
        errorBody.put("error", innerError);
        return ResponseEntity.status(status).body(errorBody);
    }
}
