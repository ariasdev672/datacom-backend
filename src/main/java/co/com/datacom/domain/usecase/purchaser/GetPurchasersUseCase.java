package co.com.datacom.domain.usecase.purchaser;

import co.com.datacom.domain.models.purchaser.Purchaser;
import co.com.datacom.domain.models.purchaser.gateway.PurchaserRepository;

import java.util.List;

public class GetPurchasersUseCase {
    private final PurchaserRepository repository;

    public GetPurchasersUseCase(PurchaserRepository repository) {
        this.repository = repository;
    }

    public List<Purchaser> execute() {
        return repository.findAll();
    }
}
