package co.com.datacom.domain.usecase.supplier;

import co.com.datacom.domain.models.supplier.Supplier;
import co.com.datacom.domain.models.supplier.gateway.SupplierRepository;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class GetSuppliersUseCase {
    private final SupplierRepository repository;

    public List<Supplier> execute() {
        return repository.findAll();
    }
}
