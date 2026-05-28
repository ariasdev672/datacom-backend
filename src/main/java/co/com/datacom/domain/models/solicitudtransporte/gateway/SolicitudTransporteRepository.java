package co.com.datacom.domain.models.solicitudtransporte.gateway;

import co.com.datacom.domain.models.solicitudtransporte.SolicitudTransporteAereo;
import co.com.datacom.domain.models.solicitudtransporte.enums.SolicitudStatus;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SolicitudTransporteRepository {
    SolicitudTransporteAereo save(SolicitudTransporteAereo solicitud);
    Optional<SolicitudTransporteAereo> findById(UUID id);
    List<SolicitudTransporteAereo> findAll(SolicitudStatus status, String proyecto);
    boolean existsByCodigo(String codigo);
    SolicitudTransporteAereo update(UUID id, SolicitudTransporteAereo solicitud);
}
