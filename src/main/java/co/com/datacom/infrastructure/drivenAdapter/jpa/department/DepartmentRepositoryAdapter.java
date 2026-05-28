package co.com.datacom.infrastructure.drivenAdapter.jpa.department;

import co.com.datacom.domain.models.common.EstadoRegistro;
import co.com.datacom.domain.models.department.Department;
import co.com.datacom.domain.models.department.gateway.DepartmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class DepartmentRepositoryAdapter implements DepartmentRepository {

    private final DepartmentJpaRepository jpaRepository;

    @Override
    public Department save(Department department) {
        return jpaRepository.save(department);
    }

    @Override
    public Optional<Department> findById(Long id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<Department> findAll(EstadoRegistro status, String query) {
        String statusStr = status != null ? status.name() : null;
        return jpaRepository.findAllByFilters(statusStr, query);
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public boolean existsByCode(String code) {
        if (code == null || code.isBlank())
            return false;
        return jpaRepository.existsByCode(code);
    }
}
