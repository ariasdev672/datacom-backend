package co.com.datacom.domain.usecase.solicitudviaje;

import co.com.datacom.domain.models.solicitudviaje.SolicitudViaje;
import co.com.datacom.domain.models.solicitudviaje.gateway.SolicitudViajeRepository;
import co.com.datacom.domain.models.solicitudviaje.enums.SolicitudViajeStatus;
import lombok.RequiredArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@RequiredArgsConstructor
public class SolicitudViajeUseCase {

    private final SolicitudViajeRepository repository;

    public SolicitudViaje create(SolicitudViaje solicitudViaje) {
        if (solicitudViaje.getFechaSolicitud() == null) {
            solicitudViaje.setFechaSolicitud(LocalDate.now());
        }
        if (solicitudViaje.getStatus() == null) {
            solicitudViaje.setStatus(SolicitudViajeStatus.BORRADOR);
        }
        
        solicitudViaje.setCreatedAt(LocalDateTime.now());
        solicitudViaje.setUpdatedAt(LocalDateTime.now());
        
        // Aquí se podría implementar la lógica de generación de consecutivo si fuera necesario
        
        return repository.save(solicitudViaje);
    }

    public List<SolicitudViaje> getAll() {
        return repository.findAll();
    }

    public SolicitudViaje getById(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Solicitud de viaje no encontrada: " + id));
    }
}
