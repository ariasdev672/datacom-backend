package co.com.datacom.infrastructure.drivenAdapter.jpa.terceros;

import co.com.datacom.infrastructure.drivenAdapter.jpa.terceros.data.TerceroData;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TerceroDataRepository extends JpaRepository<TerceroData, String> {
    Optional<TerceroData> findByIdentificacion(String identificacion);
}
