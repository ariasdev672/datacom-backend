package co.com.datacom.domain.usecase.department;

import co.com.datacom.domain.models.common.EstadoRegistro;
import co.com.datacom.domain.models.department.Department;
import co.com.datacom.domain.models.department.gateway.DepartmentRepository;
import co.com.datacom.exceptions.InvalidRequestServiceException;
import co.com.datacom.exceptions.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DepartmentUseCase {

    private final DepartmentRepository repository;

    @Transactional
    public Department create(Department department) {
        if (department.getCode() != null && !department.getCode().isBlank()) {
            if (repository.existsByCode(department.getCode())) {
                throw new InvalidRequestServiceException("El código de departamento '" + department.getCode() + "' ya existe.");
            }
        }
        return repository.save(department);
    }

    public List<Department> findAll(EstadoRegistro status, String query) {
        return repository.findAll(status, query);
    }

    public Department findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Departamento no encontrado con ID: " + id));
    }

    @Transactional
    public Department update(Long id, Department updatedData) {
        Department existing = findById(id);
        
        // Validar código duplicado si cambió
        if (updatedData.getCode() != null && !updatedData.getCode().equals(existing.getCode())) {
            if (repository.existsByCode(updatedData.getCode())) {
                throw new InvalidRequestServiceException("El código '" + updatedData.getCode() + "' ya está en uso.");
            }
        }

        existing.setName(updatedData.getName());
        existing.setCode(updatedData.getCode());
        existing.setDescription(updatedData.getDescription());
        existing.setStatus(updatedData.getStatus());

        // Reemplazo completo de áreas (orphanRemoval=true en la entidad se encarga de borrar las antiguas)
        existing.getAreas().clear();
        if (updatedData.getAreas() != null) {
            updatedData.getAreas().forEach(existing::addArea);
        }

        return repository.save(existing);
    }

    @Transactional
    public void updateStatus(Long id, EstadoRegistro status) {
        Department existing = findById(id);
        existing.setStatus(status);
        repository.save(existing);
    }

    @Transactional
    public void delete(Long id) {
        if (repository.findById(id).isEmpty()) {
            throw new NotFoundException("No se puede eliminar: Departamento no encontrado con ID: " + id);
        }
        repository.deleteById(id);
    }
}
