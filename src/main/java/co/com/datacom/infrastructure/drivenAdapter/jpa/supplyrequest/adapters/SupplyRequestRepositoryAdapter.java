package co.com.datacom.infrastructure.drivenAdapter.jpa.supplyrequest.adapters;

import co.com.datacom.domain.models.supplyrequest.SupplyRequest;
import co.com.datacom.domain.models.supplyrequest.gateway.SupplyRequestRepository;
import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyrequest.SupplyRequestDataRepository;
import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyrequest.data.SupplyRequestData;
import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyrequest.mappers.SupplyRequestDataMapper;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class SupplyRequestRepositoryAdapter implements SupplyRequestRepository {

    private static final Logger log = LoggerFactory.getLogger(SupplyRequestRepositoryAdapter.class);
    private final SupplyRequestDataRepository repository;

    @Override
    @Transactional
    public SupplyRequest save(SupplyRequest supplyRequest) {
        log.info("Guardando solicitud de abastecimiento en base de datos: {}", supplyRequest.getId());

        if (supplyRequest.getId() != null) {
            Optional<SupplyRequestData> existing = repository.findById(supplyRequest.getId());
            if (existing.isPresent()) {
                SupplyRequestData data = existing.get();
                SupplyRequestDataMapper.updateData(data, supplyRequest);
                var savedData = repository.save(data);
                return SupplyRequestDataMapper.toEntity(savedData);
            }
        }

        var data = SupplyRequestDataMapper.toData(supplyRequest);
        var savedData = repository.save(data);
        return SupplyRequestDataMapper.toEntity(savedData);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<SupplyRequest> findById(String id) {
        return repository.findByIdWithProjects(id).map(data -> {
            initializeLazyCollections(data);
            return SupplyRequestDataMapper.toEntity(data);
        });
    }

    private void initializeLazyCollections(SupplyRequestData data) {
        if (data.getProyectos() != null) {
            data.getProyectos().forEach(project -> {
                if (project.getProductosServicios() != null) {
                    project.getProductosServicios().size();
                }
            });
        }
        if (data.getHistorial() != null) {
            data.getHistorial().size();
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<SupplyRequest> findAll() {
        return repository.findAll().stream()
                .map(SupplyRequestDataMapper::toEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void deleteById(String id) {
        log.info("Eliminando solicitud de abastecimiento con ID: {}", id);
        repository.deleteById(id);
    }
}
