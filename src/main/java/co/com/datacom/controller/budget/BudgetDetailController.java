package co.com.datacom.controller.budget;

import co.com.datacom.domain.models.budget.BudgetDetail;
import co.com.datacom.domain.usecase.budget.BudgetDetailUseCase;
import co.com.datacom.dto.budget.BudgetDetailDtoMapper;
import co.com.datacom.dto.budget.BudgetDetailResponseDto;
import co.com.datacom.dto.budget.CreateBudgetDetailDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/budget/{budgetId}/details")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class BudgetDetailController {

    private final BudgetDetailUseCase useCase;
    private final BudgetDetailDtoMapper mapper;

    @PostMapping
    public ResponseEntity<BudgetDetailResponseDto> create(
            @PathVariable String budgetId,
            @Valid @RequestBody CreateBudgetDetailDto dto) {
        BudgetDetail created = useCase.create(budgetId, mapper.toDomain(budgetId, dto));
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toResponse(created));
    }

    @GetMapping
    public ResponseEntity<List<BudgetDetailResponseDto>> findAll(@PathVariable String budgetId) {
        List<BudgetDetailResponseDto> results = useCase.findAllByBudgetId(budgetId).stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(results);
    }

    @GetMapping("/{detailId}")
    public ResponseEntity<BudgetDetailResponseDto> findById(
            @PathVariable String budgetId,
            @PathVariable String detailId) {
        return ResponseEntity.ok(mapper.toResponse(useCase.findById(budgetId, detailId)));
    }

    @PutMapping("/{detailId}")
    public ResponseEntity<BudgetDetailResponseDto> update(
            @PathVariable String budgetId,
            @PathVariable String detailId,
            @Valid @RequestBody CreateBudgetDetailDto dto) {
        BudgetDetail updated = useCase.update(budgetId, detailId, mapper.toDomain(budgetId, dto));
        return ResponseEntity.ok(mapper.toResponse(updated));
    }

    @DeleteMapping("/{detailId}")
    public ResponseEntity<Void> delete(
            @PathVariable String budgetId,
            @PathVariable String detailId) {
        useCase.delete(budgetId, detailId);
        return ResponseEntity.noContent().build();
    }
}
