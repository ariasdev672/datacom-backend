package co.com.datacom.infrastructure.drivenAdapter.jpa.purchaseservice.adapters;

import co.com.datacom.domain.models.purchaseservice.PurchaseService;
import co.com.datacom.domain.models.purchaseservice.gateway.PurchaseServiceRepository;
import co.com.datacom.infrastructure.drivenAdapter.jpa.purchaseservice.PurchaseServiceDataRepository;
import co.com.datacom.infrastructure.drivenAdapter.jpa.purchaseservice.data.PurchaseServiceData;
import co.com.datacom.infrastructure.drivenAdapter.jpa.purchaseservice.mapper.PurchaseServiceDataMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class PurchaseServiceDataRepositoryAdapter implements PurchaseServiceRepository {

    private final PurchaseServiceDataRepository repository;

    @Override
    @Transactional
    public PurchaseService save(PurchaseService purchaseService) {
        var data = PurchaseServiceDataMapper.toData(purchaseService);
        PurchaseServiceDataMapper.linkProducts(data);
        var saved = repository.save(data);
        return PurchaseServiceDataMapper.toDomain(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<PurchaseService> findById(String id) {
        return repository.findById(id).map(PurchaseServiceDataMapper::toDomain);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PurchaseService> findByIdQuote(String idQuote) {
        return repository.findByIdQuote(idQuote).stream()
                .map(PurchaseServiceDataMapper::toDomain)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<PurchaseService> findAll() {
        return repository.findAll().stream()
                .map(PurchaseServiceDataMapper::toDomain)
                .toList();
    }

    @Override
    @Transactional
    public void deleteById(String id) {
        repository.deleteById(id);
    }
}
