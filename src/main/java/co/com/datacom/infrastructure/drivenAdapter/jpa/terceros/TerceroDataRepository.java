package co.com.datacom.infrastructure.drivenAdapter.jpa.terceros;

import co.com.datacom.infrastructure.drivenAdapter.jpa.terceros.data.TerceroData;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TerceroDataRepository extends JpaRepository<TerceroData, String> {
}
