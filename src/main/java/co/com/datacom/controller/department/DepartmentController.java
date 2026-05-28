package co.com.datacom.controller.department;

import co.com.datacom.domain.models.common.EstadoRegistro;
import co.com.datacom.domain.models.department.Department;
import co.com.datacom.domain.usecase.department.DepartmentUseCase;
import co.com.datacom.dto.department.CreateDepartmentDto;
import co.com.datacom.dto.department.DepartmentDtoMapper;
import co.com.datacom.dto.department.DepartmentResponseDto;
import co.com.datacom.dto.department.UpdateDepartmentDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/departments")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class DepartmentController {

    private final DepartmentUseCase useCase;
    private final DepartmentDtoMapper mapper;

    @PostMapping
    public ResponseEntity<DepartmentResponseDto> create(@Valid @RequestBody CreateDepartmentDto dto) {
        Department created = useCase.create(mapper.toDomain(dto));
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toResponse(created));
    }

    @GetMapping
    public ResponseEntity<List<DepartmentResponseDto>> findAll(
            @RequestParam(required = false) EstadoRegistro status,
            @RequestParam(required = false) String q) {
        List<DepartmentResponseDto> results = useCase.findAll(status, q).stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(results);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DepartmentResponseDto> findById(@PathVariable Long id) {
        return ResponseEntity.ok(mapper.toResponse(useCase.findById(id)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DepartmentResponseDto> update(
            @PathVariable Long id,
            @Valid @RequestBody UpdateDepartmentDto dto) {
        // Para simplificar el mapeo de actualización, convertimos DTO a entidad de dominio parcial
        Department updateData = Department.builder()
                .name(dto.getName())
                .code(dto.getCode())
                .description(dto.getDescription())
                .status(dto.getStatus())
                .areas(dto.getAreas() != null 
                    ? dto.getAreas().stream().map(mapper::toAreaDomain).collect(Collectors.toList()) 
                    : null)
                .build();
        
        Department updated = useCase.update(id, updateData);
        return ResponseEntity.ok(mapper.toResponse(updated));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Void> updateStatus(
            @PathVariable Long id,
            @RequestParam EstadoRegistro status) {
        useCase.updateStatus(id, status);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        useCase.delete(id);
        return ResponseEntity.noContent().build();
    }
}
