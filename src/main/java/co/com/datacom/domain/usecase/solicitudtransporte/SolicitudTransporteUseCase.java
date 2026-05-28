package co.com.datacom.domain.usecase.solicitudtransporte;

import co.com.datacom.domain.models.solicitudtransporte.Pasajero;
import co.com.datacom.domain.models.solicitudtransporte.SolicitudTransporteAereo;
import co.com.datacom.domain.models.solicitudtransporte.enums.SolicitudStatus;
import co.com.datacom.domain.models.solicitudtransporte.gateway.SolicitudTransporteRepository;
import co.com.datacom.exceptions.InvalidRequestServiceException;
import co.com.datacom.exceptions.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SolicitudTransporteUseCase {

    private final SolicitudTransporteRepository repository;

    public SolicitudTransporteAereo create(SolicitudTransporteAereo solicitud) {
        if (repository.existsByCodigo(solicitud.getCodigo())) {
            throw new InvalidRequestServiceException("El código de solicitud " + solicitud.getCodigo() + " ya existe");
        }
        solicitud.setStatus(SolicitudStatus.BORRADOR);
        return repository.save(solicitud);
    }

    public List<SolicitudTransporteAereo> findAll(SolicitudStatus status, String proyecto) {
        return repository.findAll(status, proyecto);
    }

    public SolicitudTransporteAereo findById(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Solicitud de transporte no encontrada con ID: " + id));
    }

    public SolicitudTransporteAereo update(UUID id, SolicitudTransporteAereo solicitud) {
        SolicitudTransporteAereo existing = findById(id);
        solicitud.setIdSolicitud(id);
        solicitud.setCreatedAt(existing.getCreatedAt());
        return repository.save(solicitud);
    }

    public SolicitudTransporteAereo updatePasajeros(UUID id, List<Pasajero> pasajeros) {
        SolicitudTransporteAereo existing = findById(id);
        existing.setPasajeros(pasajeros);
        return repository.save(existing);
    }

    public SolicitudTransporteAereo updateStatus(UUID id, SolicitudStatus status) {
        SolicitudTransporteAereo existing = findById(id);
        existing.setStatus(status);
        return repository.save(existing);
    }
}
