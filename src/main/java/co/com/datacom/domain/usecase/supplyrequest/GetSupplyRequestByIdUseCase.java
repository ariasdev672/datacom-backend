package co.com.datacom.domain.usecase.supplyrequest;

import co.com.datacom.domain.models.supplyrequest.SupplyRequest;
import co.com.datacom.domain.models.supplyrequest.gateway.SupplyRequestRepository;
import lombok.RequiredArgsConstructor;

import java.util.Optional;

/**
 * Caso de uso para obtener una solicitud de abastecimiento por su identificador.
 */
@RequiredArgsConstructor
public class GetSupplyRequestByIdUseCase {
    private final SupplyRequestRepository repository;

    public Optional<SupplyRequest> execute(String id) {
        if (id == null || id.isBlank()) {
            return Optional.empty();
        }
        return repository.findById(id.trim());
    }
}
