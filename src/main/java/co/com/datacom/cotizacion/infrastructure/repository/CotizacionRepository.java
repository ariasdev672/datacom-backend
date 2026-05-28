package co.com.datacom.cotizacion.infrastructure.repository;

import co.com.datacom.cotizacion.domain.model.Cotizacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface CotizacionRepository extends JpaRepository<Cotizacion, UUID> {
    Optional<Cotizacion> findByCodigo(String codigo);
    boolean existsByCodigo(String codigo);
}
