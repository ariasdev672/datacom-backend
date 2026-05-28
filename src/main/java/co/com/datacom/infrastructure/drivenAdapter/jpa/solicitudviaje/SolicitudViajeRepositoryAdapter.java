package co.com.datacom.infrastructure.drivenAdapter.jpa.solicitudviaje;

import co.com.datacom.domain.models.solicitudviaje.SolicitudViaje;
import co.com.datacom.domain.models.solicitudviaje.gateway.SolicitudViajeRepository;
import co.com.datacom.infrastructure.drivenAdapter.jpa.solicitudviaje.data.SolicitudViajeData;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class SolicitudViajeRepositoryAdapter implements SolicitudViajeRepository {

    private final SolicitudViajeJpaRepository repository;

    @Override
    public SolicitudViaje save(SolicitudViaje solicitudViaje) {
        SolicitudViajeData data = SolicitudViajeMapper.toData(solicitudViaje);
        SolicitudViajeData saved = repository.save(data);
        return SolicitudViajeMapper.toDomain(saved);
    }

    @Override
    public Optional<SolicitudViaje> findById(String id) {
        return repository.findById(id).map(SolicitudViajeMapper::toDomain);
    }

    @Override
    public List<SolicitudViaje> findAll() {
        return repository.findAll().stream()
                .map(SolicitudViajeMapper::toDomain)
                .collect(Collectors.toList());
    }
}
