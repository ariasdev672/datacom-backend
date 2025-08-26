package co.com.datacom.infrastructure.drivenAdapter.jpa.terceros.adapters;

import co.com.datacom.domain.models.terceros.TerceroDomain;
import co.com.datacom.domain.models.terceros.gateway.TerceroDomainGateway;
import co.com.datacom.infrastructure.drivenAdapter.jpa.terceros.TerceroDataRepository;
import co.com.datacom.infrastructure.drivenAdapter.jpa.terceros.data.TerceroData;
import co.com.datacom.infrastructure.drivenAdapter.jpa.terceros.mappers.TerceroDataMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TerceroDataRepositoryAdapter implements TerceroDomainGateway {

    private final TerceroDataRepository terceroDataRepository;

    @Override
    public TerceroDomain findById(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("El id del tercero es requerido");
        }
        Optional<TerceroData> dataOpt = terceroDataRepository.findById(id);
        if (dataOpt.isEmpty()) {
            return null;
        }
        return TerceroDataMapper.toDomain(dataOpt.get());
    }
}

