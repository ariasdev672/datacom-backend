package co.com.datacom.domain.usecase.supplyorder;

import co.com.datacom.domain.models.supplyorder.SupplyOrder;
import co.com.datacom.domain.models.supplyorder.gateway.SupplyOrderRepository;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class GetFullyApprovedSupplyOrdersUseCase {
    private final SupplyOrderRepository repository;

    public List<SupplyOrder> execute() {
        return repository.findFullyApproved();
    }
}
