package co.com.datacom.infrastructure.drivenAdapter.jpa.supplier.adapters;

import co.com.datacom.domain.models.supplier.Supplier;
import co.com.datacom.domain.models.supplier.gateway.SupplierRepository;
import co.com.datacom.infrastructure.drivenAdapter.jpa.supplier.SupplierDataRepository;
import co.com.datacom.infrastructure.drivenAdapter.jpa.supplier.mapper.SupplierDataMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
@Repository
@RequiredArgsConstructor
public class SupplierDataRepositoryAdapter implements SupplierRepository {

    private final SupplierDataRepository repository;

    @Override
    public Supplier save(Supplier supplier) {
        var data = SupplierDataMapper.toData(supplier);
        var saved = repository.save(data);
        return SupplierDataMapper.toDomain(saved);
    }

    @Override
    public Optional<Supplier> findById(String id) {
        return repository.findById(id).map(SupplierDataMapper::toDomain);
    }

    @Override
    public Optional<Supplier> findByNit(String nit) {
        return repository.findByNit(nit).map(SupplierDataMapper::toDomain);
    }

    @Override
    public List<Supplier> findAll() {
        return repository.findAll().stream().map(SupplierDataMapper::toDomain).collect(Collectors.toList());
    }

    @Override
    public void deleteById(String id) {
        repository.deleteById(id);
    }

    @Override
    public co.com.datacom.domain.models.shared.PagedResult<Supplier> search(String name, String nit, int page,
            int size) {
        org.springframework.data.domain.PageRequest pageable = org.springframework.data.domain.PageRequest.of(page,
                size);
        var pageResult = repository.search(nullIfBlank(name), nullIfBlank(nit), pageable);
        List<Supplier> items = pageResult.getContent().stream().map(SupplierDataMapper::toDomain)
                .collect(java.util.stream.Collectors.toList());
        return co.com.datacom.domain.models.shared.PagedResult.<Supplier>builder()
                .items(items)
                .totalElements(pageResult.getTotalElements())
                .totalPages(pageResult.getTotalPages())
                .page(page)
                .size(size)
                .build();
    }

    private String nullIfBlank(String value) {
        return (value == null || value.isBlank()) ? null : value;
    }
}
