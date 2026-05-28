package co.com.datacom.infrastructure.drivenAdapter.jpa.solicitudtransporte;

import co.com.datacom.domain.models.solicitudtransporte.SolicitudTransporteAereo;
import co.com.datacom.domain.models.solicitudtransporte.enums.SolicitudStatus;
import co.com.datacom.domain.models.solicitudtransporte.gateway.SolicitudTransporteRepository;
import co.com.datacom.infrastructure.drivenAdapter.jpa.solicitudtransporte.data.SolicitudTransporteAereoData;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class SolicitudTransporteRepositoryAdapter implements SolicitudTransporteRepository {

    private final SolicitudTransporteJpaRepository repository;
    private final SolicitudTransporteMapper mapper;

    @Override
    public SolicitudTransporteAereo save(SolicitudTransporteAereo solicitud) {
        SolicitudTransporteAereoData data = mapper.toData(solicitud);
        return mapper.toDomain(repository.save(data));
    }

    @Override
    public Optional<SolicitudTransporteAereo> findById(UUID id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<SolicitudTransporteAereo> findAll(SolicitudStatus status, String proyecto) {
        String statusStr = status != null ? status.name() : null;
        return repository.findAllByFilters(statusStr, proyecto).stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public boolean existsByCodigo(String codigo) {
        return repository.existsByCodigo(codigo);
    }

    @Override
    public SolicitudTransporteAereo update(UUID id, SolicitudTransporteAereo solicitud) {
        solicitud.setIdSolicitud(id);
        return save(solicitud);
    }
}
