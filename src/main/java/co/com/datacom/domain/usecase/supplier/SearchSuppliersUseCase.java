package co.com.datacom.domain.usecase.supplier;

import co.com.datacom.domain.models.shared.PagedResult;
import co.com.datacom.domain.models.supplier.Supplier;
import co.com.datacom.domain.models.supplier.gateway.SupplierRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class SearchSuppliersUseCase {
    private final SupplierRepository repository;

    public PagedResult<Supplier> execute(String name, String nit, int page, int size) {
        int safePage = Math.max(page, 0);
        int safeSize = size <= 0 ? 10 : Math.min(size, 200);
        return repository.search(name, nit, safePage, safeSize);
    }
}
