package co.com.datacom.domain.usecase.requisicion;

import co.com.datacom.domain.models.requisicion.Requisicion;
import co.com.datacom.domain.models.requisicion.gateway.RequisicionRepository;
import co.com.datacom.domain.models.shared.exceptions.BusinessException;
import lombok.RequiredArgsConstructor;

/**
 * Retrieves a single requisicion by its ID.
 * Throws BusinessException (404) if not found.
 */
@RequiredArgsConstructor
public class GetRequisicionByIdUseCase {

    private final RequisicionRepository repository;

    public Requisicion execute(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new co.com.datacom.exceptions.NotFoundException(
                        "Requisición no encontrada con ID: " + id));
    }
}
