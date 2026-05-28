package co.com.datacom.infrastructure.drivenAdapter.jpa.solicitudviaje;

import co.com.datacom.infrastructure.drivenAdapter.jpa.solicitudviaje.data.SolicitudViajeData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;

public interface SolicitudViajeJpaRepository extends JpaRepository<SolicitudViajeData, String> {
}
