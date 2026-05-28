package co.com.datacom.infrastructure.drivenAdapter.jpa.requisicion.adapters;

import co.com.datacom.domain.models.requisicion.Requisicion;
import co.com.datacom.domain.models.requisicion.RequisicionItem;
import co.com.datacom.domain.models.requisicion.RequisicionStatus;
import co.com.datacom.domain.models.requisicion.gateway.RequisicionRepository;
import co.com.datacom.exceptions.NotFoundException;
import co.com.datacom.infrastructure.drivenAdapter.jpa.requisicion.RequisicionDataRepository;
import co.com.datacom.infrastructure.drivenAdapter.jpa.requisicion.data.RequisicionData;
import co.com.datacom.infrastructure.drivenAdapter.jpa.requisicion.mappers.RequisicionMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class RequisicionDataRepositoryAdapter implements RequisicionRepository {

    private final RequisicionDataRepository repository;

    @Override
    public Requisicion save(Requisicion requisicion) {
        if (requisicion.getId() == null) {
            requisicion.setId(UUID.randomUUID().toString());
        }
        if (requisicion.getItems() != null) {
            requisicion.getItems().forEach(item -> {
                if (item.getId() == null) {
                    item.setId(UUID.randomUUID().toString());
                }
            });
        }
        RequisicionData data = RequisicionMapper.toData(requisicion);
        return RequisicionMapper.toDomain(repository.save(data));
    }

    @Override
    public Optional<Requisicion> findById(String id) {
        return repository.findById(id).map(RequisicionMapper::toDomain);
    }

    @Override
    public List<Requisicion> findAll() {
        return repository.findAll().stream()
                .map(RequisicionMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Requisicion> findAllByStatus(RequisicionStatus status) {
        return repository.findAllByStatus(status.name()).stream()
                .map(RequisicionMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Requisicion updateItems(String id, List<RequisicionItem> items) {
        RequisicionData existing = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Requisición no encontrada: " + id));

        items.forEach(item -> {
            if (item.getId() == null) {
                item.setId(UUID.randomUUID().toString());
            }
        });
        
        existing.setItems(items.stream().map(RequisicionMapper::toData).collect(Collectors.toList()));
        return RequisicionMapper.toDomain(repository.save(existing));
    }

    @Override
    public Requisicion updateStatus(String id, RequisicionStatus status) {
        RequisicionData existing = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Requisición no encontrada: " + id));
        
        existing.setStatus(status.name());
        return RequisicionMapper.toDomain(repository.save(existing));
    }

    @Override
    public void deleteById(String id) {
        if (!repository.existsById(id)) {
            throw new NotFoundException("Requisición no encontrada: " + id);
        }
        repository.deleteById(id);
    }
}
