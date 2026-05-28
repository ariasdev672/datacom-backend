package co.com.datacom.infrastructure.drivenAdapter.jpa.terceros.adapters;

import co.com.datacom.domain.models.terceros.TerceroDomain;
import co.com.datacom.domain.models.terceros.gateway.TerceroDomainGateway;
import co.com.datacom.infrastructure.drivenAdapter.jpa.terceros.TerceroDataRepository;
import co.com.datacom.infrastructure.drivenAdapter.jpa.terceros.data.TerceroData;
import co.com.datacom.infrastructure.drivenAdapter.jpa.terceros.mappers.TerceroDataMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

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

    @Override
    public TerceroDomain save(TerceroDomain domain) {
        TerceroData data = TerceroDataMapper.toData(domain);
        TerceroData saved = terceroDataRepository.save(data);
        return TerceroDataMapper.toDomain(saved);
    }

    @Override
    public List<TerceroDomain> saveAll(List<TerceroDomain> domainList) {
        List<TerceroData> entities = domainList.stream()
                .map(TerceroDataMapper::toData)
                .collect(Collectors.toList());
        List<TerceroData> saved = terceroDataRepository.saveAll(entities);
        return saved.stream()
                .map(TerceroDataMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<TerceroDomain> findAll() {
        return terceroDataRepository.findAll()
                .stream()
                .map(TerceroDataMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteById(String id) {
        terceroDataRepository.deleteById(id);
    }

    @Override
    public TerceroDomain findByIdentificacion(String identificacion) {
        return terceroDataRepository.findByIdentificacion(identificacion)
                .map(TerceroDataMapper::toDomain)
                .orElse(null);
    }
}

