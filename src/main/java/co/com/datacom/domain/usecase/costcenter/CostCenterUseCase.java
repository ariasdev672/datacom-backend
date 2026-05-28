package co.com.datacom.domain.usecase.costcenter;

import co.com.datacom.domain.models.costcenter.CostCenter;
import co.com.datacom.domain.models.costcenter.CostCenterState;
import co.com.datacom.domain.models.costcenter.gateway.CostCenterRepository;
import co.com.datacom.exceptions.InvalidRequestServiceException;
import co.com.datacom.exceptions.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CostCenterUseCase {

    private final CostCenterRepository repository;

    @Transactional
    public CostCenter create(CostCenter costCenter) {
        // Validaciones estrictas requeridas para evitar nulos y vacíos
        if (costCenter.getId() == null || costCenter.getId().trim().isEmpty()) {
            throw new InvalidRequestServiceException("El ID (UUID) es requerido.");
        }
        if (costCenter.getName() == null || costCenter.getName().trim().isEmpty()) {
            throw new InvalidRequestServiceException("El nombre del centro de costo no puede estar vacío ni ser nulo.");
        }
        if (costCenter.getBudget() == null) {
            throw new InvalidRequestServiceException("El presupuesto asignado es requerido.");
        }
        if (costCenter.getBudget().compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidRequestServiceException("El presupuesto debe ser un valor positivo mayor a cero.");
        }
        if (costCenter.getState() == null) {
            throw new InvalidRequestServiceException("El estado es requerido.");
        }
        if (costCenter.getCode() == null || costCenter.getCode().trim().isEmpty()) {
            throw new InvalidRequestServiceException("El código es requerido.");
        }

        if (repository.existsByCode(costCenter.getCode())) {
            throw new InvalidRequestServiceException("El código de centro de costo '" + costCenter.getCode() + "' ya existe.");
        }

        return repository.save(costCenter);
    }

    public List<CostCenter> findAll(CostCenterState state, String query) {
        return repository.findAll(state, query);
    }

    public CostCenter findById(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new InvalidRequestServiceException("El ID es requerido.");
        }
        return repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Centro de costo no encontrado con ID: " + id));
    }

    @Transactional
    public CostCenter update(String id, CostCenter updatedData) {
        CostCenter existing = findById(id);

        if (updatedData.getName() == null || updatedData.getName().trim().isEmpty()) {
            throw new InvalidRequestServiceException("El nombre del centro de costo no puede estar vacío ni ser nulo.");
        }
        if (updatedData.getBudget() == null) {
            throw new InvalidRequestServiceException("El presupuesto asignado es requerido.");
        }
        if (updatedData.getBudget().compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidRequestServiceException("El presupuesto debe ser un valor positivo mayor a cero.");
        }
        if (updatedData.getState() == null) {
            throw new InvalidRequestServiceException("El estado es requerido.");
        }

        // Validar código único si cambia
        if (updatedData.getCode() != null && !updatedData.getCode().equals(existing.getCode())) {
            if (repository.existsByCode(updatedData.getCode())) {
                throw new InvalidRequestServiceException("El código '" + updatedData.getCode() + "' ya está en uso.");
            }
            existing.setCode(updatedData.getCode());
        }

        existing.setName(updatedData.getName().trim());
        existing.setBudget(updatedData.getBudget());
        existing.setState(updatedData.getState());

        return repository.save(existing);
    }

    @Transactional
    public void updateState(String id, CostCenterState state) {
        if (state == null) {
            throw new InvalidRequestServiceException("El estado es requerido.");
        }
        CostCenter existing = findById(id);
        existing.setState(state);
        repository.save(existing);
    }

    @Transactional
    public void delete(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new InvalidRequestServiceException("El ID es requerido.");
        }
        if (repository.findById(id).isEmpty()) {
            throw new NotFoundException("No se puede eliminar: Centro de costo no encontrado con ID: " + id);
        }
        repository.deleteById(id);
    }
}
