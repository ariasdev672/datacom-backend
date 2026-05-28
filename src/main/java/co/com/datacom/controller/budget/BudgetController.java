package co.com.datacom.controller.budget;

import co.com.datacom.domain.models.budget.Budget;
import co.com.datacom.domain.usecase.budget.BudgetUseCase;
import co.com.datacom.dto.budget.BudgetDtoMapper;
import co.com.datacom.dto.budget.BudgetResponseDto;
import co.com.datacom.dto.budget.CreateBudgetDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/budget")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class BudgetController {

    private final BudgetUseCase useCase;
    private final BudgetDtoMapper mapper;

    @PostMapping
    public ResponseEntity<BudgetResponseDto> create(@Valid @RequestBody CreateBudgetDto dto) {
        Budget created = useCase.create(mapper.toDomain(dto));
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toResponse(created));
    }

    @GetMapping
    public ResponseEntity<List<BudgetResponseDto>> findAll(
            @RequestParam(required = false) Integer fiscalYear,
            @RequestParam(required = false) String q) {
        List<BudgetResponseDto> results = useCase.findAll(fiscalYear, q).stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(results);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BudgetResponseDto> findById(@PathVariable String id) {
        return ResponseEntity.ok(mapper.toResponse(useCase.findById(id)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BudgetResponseDto> update(
            @PathVariable String id,
            @Valid @RequestBody CreateBudgetDto dto) {
        Budget updated = useCase.update(id, mapper.toDomain(dto));
        return ResponseEntity.ok(mapper.toResponse(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        useCase.delete(id);
        return ResponseEntity.noContent().build();
    }
}
