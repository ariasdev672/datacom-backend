package co.com.datacom.infrastructure.drivenAdapter.jpa.purchaser.adapters;

import co.com.datacom.domain.models.purchaser.Purchaser;
import co.com.datacom.domain.models.purchaser.gateway.PurchaserRepository;
import co.com.datacom.infrastructure.drivenAdapter.jpa.purchaser.PurchaseDataRepository;
import co.com.datacom.infrastructure.drivenAdapter.jpa.purchaser.mapper.PurchaserDataMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class PurchaserDataRepositoryAdapter implements PurchaserRepository {

    private final PurchaseDataRepository repository;

    @Override
    public Purchaser save(Purchaser purchaser) {
        var data = PurchaserDataMapper.toData(purchaser);
        var saved = repository.save(data);
        return PurchaserDataMapper.toDomain(saved);
    }

    @Override
    public Optional<Purchaser> findById(String id) {
        return repository.findById(id).map(PurchaserDataMapper::toDomain);
    }

    @Override
    public List<Purchaser> findAll() {
        return repository.findAll().stream()
                .map(PurchaserDataMapper::toDomain)
                .toList();
    }

    @Override
    public void deleteById(String id) {
        repository.deleteById(id);
    }
}
