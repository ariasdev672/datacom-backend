package co.com.datacom.domain.usecase.budget;

import co.com.datacom.domain.models.budget.BudgetDetail;
import co.com.datacom.domain.models.budget.gateway.BudgetDetailRepository;
import co.com.datacom.domain.models.budget.gateway.BudgetRepository;
import co.com.datacom.exceptions.InvalidRequestServiceException;
import co.com.datacom.exceptions.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class BudgetDetailUseCase {

    private final BudgetDetailRepository detailRepository;
    private final BudgetRepository budgetRepository;

    @Transactional
    public BudgetDetail create(String budgetId, BudgetDetail detail) {
        validateBudgetExists(budgetId);
        validateDetail(detail);

        detail.setId(UUID.randomUUID().toString());
        detail.setBudgetId(budgetId);

        return detailRepository.save(detail);
    }

    public List<BudgetDetail> findAllByBudgetId(String budgetId) {
        validateBudgetExists(budgetId);
        return detailRepository.findAllByBudgetId(budgetId);
    }

    public BudgetDetail findById(String budgetId, String detailId) {
        validateBudgetExists(budgetId);
        return detailRepository.findByIdAndBudgetId(detailId, budgetId)
                .orElseThrow(() -> new NotFoundException(
                        "Detalle de presupuesto no encontrado con ID: " + detailId));
    }

    @Transactional
    public BudgetDetail update(String budgetId, String detailId, BudgetDetail updatedData) {
        BudgetDetail existing = findById(budgetId, detailId);
        validateDetail(updatedData);

        existing.setAreaName(updatedData.getAreaName().trim());
        existing.setDescription(updatedData.getDescription().trim());
        existing.setQuantity(updatedData.getQuantity());
        existing.setSpentAmount(updatedData.getSpentAmount());
        existing.setOrderTotal(updatedData.getOrderTotal());

        return detailRepository.save(existing);
    }

    @Transactional
    public void delete(String budgetId, String detailId) {
        BudgetDetail existing = findById(budgetId, detailId);
        detailRepository.deleteById(existing.getId());
    }

    private void validateBudgetExists(String budgetId) {
        if (budgetId == null || budgetId.trim().isEmpty()) {
            throw new InvalidRequestServiceException("El ID del presupuesto es requerido.");
        }
        if (budgetRepository.findById(budgetId).isEmpty()) {
            throw new InvalidRequestServiceException(
                    "El presupuesto con ID '" + budgetId + "' no está registrado en el sistema.");
        }
    }

    private void validateDetail(BudgetDetail detail) {
        if (detail.getAreaName() == null || detail.getAreaName().trim().isEmpty()) {
            throw new InvalidRequestServiceException("El nombre del área es requerido.");
        }
        if (detail.getDescription() == null || detail.getDescription().trim().isEmpty()) {
            throw new InvalidRequestServiceException("La descripción es requerida.");
        }
        if (detail.getQuantity() == null || detail.getQuantity() < 1) {
            throw new InvalidRequestServiceException("La cantidad debe ser al menos 1.");
        }
        validatePositiveAmount(detail.getSpentAmount(), "valor gastado");
        validatePositiveAmount(detail.getOrderTotal(), "total del pedido");
    }

    private void validatePositiveAmount(BigDecimal amount, String fieldLabel) {
        if (amount == null) {
            throw new InvalidRequestServiceException("El " + fieldLabel + " es requerido.");
        }
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidRequestServiceException("El " + fieldLabel + " debe ser mayor a cero.");
        }
    }
}
