package co.com.datacom.repository;

import co.com.datacom.entity.PuestoTrabajo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface PuestoTrabajoRepository extends JpaRepository<PuestoTrabajo, String> {
    Optional<PuestoTrabajo> findByCodigoCargo(String codigoCargo);
}
