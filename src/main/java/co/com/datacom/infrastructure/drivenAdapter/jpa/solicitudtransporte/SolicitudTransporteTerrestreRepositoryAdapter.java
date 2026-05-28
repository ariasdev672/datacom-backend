package co.com.datacom.infrastructure.drivenAdapter.jpa.solicitudtransporte;

import co.com.datacom.domain.models.solicitudtransporte.SolicitudTransporteTerrestre;
import co.com.datacom.domain.models.solicitudtransporte.gateway.SolicitudTransporteTerrestreRepository;
import co.com.datacom.infrastructure.drivenAdapter.jpa.solicitudtransporte.data.SolicitudTransporteTerrestreData;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import co.com.datacom.domain.models.solicitudtransporte.enums.SolicitudStatus;

/**
 * Adaptador de persistencia que implementa el gateway de dominio.
 */
@Component
@RequiredArgsConstructor
public class SolicitudTransporteTerrestreRepositoryAdapter implements SolicitudTransporteTerrestreRepository {

    private final SolicitudTransporteTerrestreJpaRepository repository;
    private final SolicitudTransporteTerrestreMapper mapper;

    @Override
    public SolicitudTransporteTerrestre save(SolicitudTransporteTerrestre solicitud) {
        SolicitudTransporteTerrestreData data = mapper.toData(solicitud);
        return mapper.toDomain(repository.save(data));
    }

    @Override
    public Optional<SolicitudTransporteTerrestre> findById(UUID id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<SolicitudTransporteTerrestre> findAll(SolicitudStatus status, String proyecto) {
        return repository.findAllFiltered(status, proyecto).stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public boolean existsByCodigo(String codigo) {
        return repository.existsByCodigo(codigo);
    }

    @Override
    public void deletePasajerosBySolicitudId(UUID id) {
        repository.deletePasajerosBySolicitudId(id);
    }

    @Override
    public void delete(UUID id) {
        repository.deleteById(id);
    }
}
