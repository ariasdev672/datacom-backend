package co.com.datacom.domain.usecase.budget;

import co.com.datacom.domain.models.budget.Budget;
import co.com.datacom.domain.models.budget.gateway.BudgetRepository;
import co.com.datacom.domain.models.costcenter.gateway.CostCenterRepository;
import co.com.datacom.exceptions.InvalidRequestServiceException;
import co.com.datacom.exceptions.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BudgetUseCase {

    private final BudgetRepository repository;
    private final CostCenterRepository costCenterRepository;

    @Transactional
    public Budget create(Budget budget) {
        if (budget.getId() == null || budget.getId().trim().isEmpty()) {
            throw new InvalidRequestServiceException("El ID (UUID) es requerido.");
        }
        if (budget.getName() == null || budget.getName().trim().isEmpty()) {
            throw new InvalidRequestServiceException("El nombre del presupuesto no puede estar vacío ni ser nulo.");
        }
        if (budget.getFiscalYear() == null) {
            throw new InvalidRequestServiceException("El año fiscal es requerido.");
        }
        if (budget.getResponsibleArea() == null || budget.getResponsibleArea().trim().isEmpty()) {
            throw new InvalidRequestServiceException("El área responsable es requerida.");
        }
        if (budget.getCostCenterId() == null || budget.getCostCenterId().trim().isEmpty()) {
            throw new InvalidRequestServiceException("El centro de costo es requerido.");
        }

        if (costCenterRepository.findById(budget.getCostCenterId()).isEmpty()) {
            throw new InvalidRequestServiceException(
                "El centro de costo con ID '" + budget.getCostCenterId() + "' no está registrado en el sistema.");
        }

        return repository.save(budget);
    }

    public List<Budget> findAll(Integer fiscalYear, String query) {
        return repository.findAll(fiscalYear, query);
    }

    public Budget findById(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new InvalidRequestServiceException("El ID es requerido.");
        }
        return repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Presupuesto no encontrado con ID: " + id));
    }

    @Transactional
    public Budget update(String id, Budget updatedData) {
        Budget existing = findById(id);

        if (updatedData.getName() == null || updatedData.getName().trim().isEmpty()) {
            throw new InvalidRequestServiceException("El nombre del presupuesto no puede estar vacío ni ser nulo.");
        }
        if (updatedData.getFiscalYear() == null) {
            throw new InvalidRequestServiceException("El año fiscal es requerido.");
        }
        if (updatedData.getResponsibleArea() == null || updatedData.getResponsibleArea().trim().isEmpty()) {
            throw new InvalidRequestServiceException("El área responsable es requerida.");
        }

        if (updatedData.getCostCenterId() != null && !updatedData.getCostCenterId().trim().isEmpty()) {
            if (costCenterRepository.findById(updatedData.getCostCenterId()).isEmpty()) {
                throw new InvalidRequestServiceException(
                    "El centro de costo con ID '" + updatedData.getCostCenterId() + "' no está registrado en el sistema.");
            }
            existing.setCostCenterId(updatedData.getCostCenterId());
        }

        existing.setName(updatedData.getName().trim());
        existing.setFiscalYear(updatedData.getFiscalYear());
        existing.setResponsibleArea(updatedData.getResponsibleArea().trim());
        if (updatedData.getStatus() != null) {
            existing.setStatus(updatedData.getStatus());
        }

        return repository.save(existing);
    }

    @Transactional
    public void delete(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new InvalidRequestServiceException("El ID es requerido.");
        }
        if (repository.findById(id).isEmpty()) {
            throw new NotFoundException("No se puede eliminar: Presupuesto no encontrado con ID: " + id);
        }
        repository.deleteById(id);
    }
}
