package co.com.datacom.domain.usecase.solicitudtransporte;

import co.com.datacom.domain.models.solicitudtransporte.PasajeroTerrestre;
import co.com.datacom.domain.models.solicitudtransporte.SolicitudTransporteTerrestre;
import co.com.datacom.domain.models.solicitudtransporte.enums.SolicitudStatus;
import co.com.datacom.domain.models.solicitudtransporte.gateway.SolicitudTransporteTerrestreRepository;
import co.com.datacom.exceptions.InvalidRequestServiceException;
import co.com.datacom.exceptions.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

/**
 * Caso de uso para la gestión de Solicitudes de Transporte Terrestre.
 * Ética: Implementa lógica de negocio resiliente y validaciones preventivas.
 */
@Service
@RequiredArgsConstructor
public class SolicitudTransporteTerrestreUseCase {

    private final SolicitudTransporteTerrestreRepository repository;

    @Transactional
    public SolicitudTransporteTerrestre create(SolicitudTransporteTerrestre solicitud) {
        if (repository.existsByCodigo(solicitud.getCodigo())) {
            throw new InvalidRequestServiceException("El código de solicitud " + solicitud.getCodigo() + " ya existe");
        }
        
        // Validación ética: Al menos un pasajero es obligatorio para justificar el gasto y el riesgo
        if (solicitud.getPasajeros() == null || solicitud.getPasajeros().isEmpty()) {
            throw new InvalidRequestServiceException("Debe incluir al menos un pasajero en la solicitud.");
        }

        solicitud.setStatus(SolicitudStatus.BORRADOR);
        
        // Asignar números correlativos a pasajeros
        for (int i = 0; i < solicitud.getPasajeros().size(); i++) {
            solicitud.getPasajeros().get(i).setNumeroPasajero(i + 1);
        }

        return repository.save(solicitud);
    }

    public List<SolicitudTransporteTerrestre> findAll(String status, String proyecto) {
        // Sanitizar parámetros: convertir cadenas vacías a null
        String statusStr = (status != null && !status.trim().isEmpty()) ? status.trim().toUpperCase() : null;
        String sanitizedProyecto = (proyecto != null && !proyecto.trim().isEmpty()) ? proyecto.trim() : null;
        
        SolicitudStatus statusEnum = null;
        if (statusStr != null) {
            try {
                statusEnum = SolicitudStatus.valueOf(statusStr);
            } catch (IllegalArgumentException e) {
                // Si el estado enviado no es válido, se ignora el filtro en lugar de fallar
                statusEnum = null;
            }
        }
        
        return repository.findAll(statusEnum, sanitizedProyecto);
    }

    public SolicitudTransporteTerrestre findById(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Solicitud de transporte terrestre no encontrada con ID: " + id));
    }

    @Transactional
    public SolicitudTransporteTerrestre update(UUID id, SolicitudTransporteTerrestre solicitud) {
        SolicitudTransporteTerrestre existing = findById(id);
        
        // Mantener integridad de ID y auditoría
        solicitud.setIdSolicitud(id);
        solicitud.setCreatedAt(existing.getCreatedAt());
        
        return repository.save(solicitud);
    }

    @Transactional
    public SolicitudTransporteTerrestre updatePasajeros(UUID id, List<PasajeroTerrestre> pasajeros) {
        SolicitudTransporteTerrestre existing = findById(id);
        
        // Limpiar pasajeros antiguos para evitar huérfanos o inconsistencias
        repository.deletePasajerosBySolicitudId(id);
        
        // Asignar nuevos correlativos
        for (int i = 0; i < pasajeros.size(); i++) {
            pasajeros.get(i).setNumeroPasajero(i + 1);
        }
        
        existing.setPasajeros(pasajeros);
        return repository.save(existing);
    }

    @Transactional
    public SolicitudTransporteTerrestre updateStatus(UUID id, SolicitudStatus status) {
        SolicitudTransporteTerrestre existing = findById(id);
        existing.setStatus(status);
        return repository.save(existing);
    }

    @Transactional
    public void delete(UUID id) {
        SolicitudTransporteTerrestre existing = findById(id);
        
        // Validación ética: Solo se permite eliminar borradores para mantener trazabilidad de procesos iniciados
        if (existing.getStatus() != SolicitudStatus.BORRADOR) {
            throw new InvalidRequestServiceException("Solo se pueden eliminar solicitudes en estado BORRADOR. " +
                    "La solicitud actual está en estado: " + existing.getStatus());
        }
        
        repository.delete(id);
    }
}
