package co.com.datacom.domain.usecase.supplyrequest;

import co.com.datacom.domain.models.supplyrequest.SupplyRequest;
import co.com.datacom.domain.models.supplyrequest.gateway.SupplyRequestRepository;
import lombok.RequiredArgsConstructor;

import java.util.List;

/**
 * Caso de uso para obtener todas las solicitudes de abastecimiento creadas.
 */
@RequiredArgsConstructor
public class GetAllSupplyRequestsUseCase {
    private final SupplyRequestRepository repository;

    public List<SupplyRequest> execute() {
        return repository.findAll();
    }
}
