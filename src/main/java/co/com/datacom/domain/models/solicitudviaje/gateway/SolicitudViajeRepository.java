package co.com.datacom.domain.models.solicitudviaje.gateway;

import co.com.datacom.domain.models.solicitudviaje.SolicitudViaje;
import java.util.List;
import java.util.Optional;

public interface SolicitudViajeRepository {
    SolicitudViaje save(SolicitudViaje solicitudViaje);
    Optional<SolicitudViaje> findById(String id);
    List<SolicitudViaje> findAll();
}
