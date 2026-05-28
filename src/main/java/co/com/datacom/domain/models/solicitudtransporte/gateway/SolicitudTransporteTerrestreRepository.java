package co.com.datacom.domain.models.solicitudtransporte.gateway;

import co.com.datacom.domain.models.solicitudtransporte.SolicitudTransporteTerrestre;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import co.com.datacom.domain.models.solicitudtransporte.enums.SolicitudStatus;

/**
 * Puerto de salida (Gateway) para la persistencia de Solicitudes de Transporte Terrestre.
 */
public interface SolicitudTransporteTerrestreRepository {
    SolicitudTransporteTerrestre save(SolicitudTransporteTerrestre solicitud);
    Optional<SolicitudTransporteTerrestre> findById(UUID id);
    List<SolicitudTransporteTerrestre> findAll(SolicitudStatus status, String proyecto);
    boolean existsByCodigo(String codigo);
    void deletePasajerosBySolicitudId(UUID id);
    void delete(UUID id);
}
