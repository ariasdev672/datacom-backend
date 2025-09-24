package co.com.datacom.domain.models.supplier.gateway;

import co.com.datacom.domain.models.shared.PagedResult;
import co.com.datacom.domain.models.supplier.Supplier;

import java.util.List;
import java.util.Optional;

public interface SupplierRepository {
    Supplier save(Supplier supplier);

    Optional<Supplier> findById(String id);

    Optional<Supplier> findByNit(String nit);

    List<Supplier> findAll();

    void deleteById(String id);

    PagedResult<Supplier> search(String name, String nit, int page, int size);
}
