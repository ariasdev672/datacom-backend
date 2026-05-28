package co.com.datacom.controller.costcenter;

import co.com.datacom.domain.models.costcenter.CostCenter;
import co.com.datacom.domain.models.costcenter.CostCenterState;
import co.com.datacom.domain.usecase.costcenter.CostCenterUseCase;
import co.com.datacom.dto.costcenter.CostCenterDtoMapper;
import co.com.datacom.dto.costcenter.CostCenterResponseDto;
import co.com.datacom.dto.costcenter.CreateCostCenterDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/cost-center")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class CostCenterController {

    private final CostCenterUseCase useCase;
    private final CostCenterDtoMapper mapper;

    @PostMapping
    public ResponseEntity<CostCenterResponseDto> create(@Valid @RequestBody CreateCostCenterDto dto) {
        CostCenter created = useCase.create(mapper.toDomain(dto));
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toResponse(created));
    }

    @GetMapping
    public ResponseEntity<List<CostCenterResponseDto>> findAll(
            @RequestParam(required = false) CostCenterState state,
            @RequestParam(required = false) String q) {
        List<CostCenterResponseDto> results = useCase.findAll(state, q).stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(results);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CostCenterResponseDto> findById(@PathVariable String id) {
        return ResponseEntity.ok(mapper.toResponse(useCase.findById(id)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CostCenterResponseDto> update(
            @PathVariable String id,
            @Valid @RequestBody CreateCostCenterDto dto) {
        CostCenter updated = useCase.update(id, mapper.toDomain(dto));
        return ResponseEntity.ok(mapper.toResponse(updated));
    }

    @PatchMapping("/{id}/state")
    public ResponseEntity<Void> updateState(
            @PathVariable String id,
            @RequestParam CostCenterState state) {
        useCase.updateState(id, state);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        useCase.delete(id);
        return ResponseEntity.noContent().build();
    }
}
