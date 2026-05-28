package co.com.datacom.domain.models.department.gateway;

import co.com.datacom.domain.models.common.EstadoRegistro;
import co.com.datacom.domain.models.department.Department;

import java.util.List;
import java.util.Optional;

public interface DepartmentRepository {
    Department save(Department department);
    Optional<Department> findById(Long id);
    List<Department> findAll(EstadoRegistro status, String query);
    void deleteById(Long id);
    boolean existsByCode(String code);
}
