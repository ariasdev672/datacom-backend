package co.com.datacom.domain.usecase.requisicion;

import co.com.datacom.domain.models.requisicion.Requisicion;
import co.com.datacom.domain.models.requisicion.RequisicionStatus;
import co.com.datacom.domain.models.requisicion.gateway.RequisicionRepository;
import co.com.datacom.exceptions.NotFoundException;
import lombok.RequiredArgsConstructor;

/**
 * Changes the status of a specific Requisición.
 */
@RequiredArgsConstructor
public class UpdateRequisicionStatusUseCase {

    private final RequisicionRepository repository;

    public Requisicion execute(String id, RequisicionStatus newStatus) {
        if (!repository.findById(id).isPresent()) {
            throw new NotFoundException("Requisición no encontrada: " + id);
        }
        return repository.updateStatus(id, newStatus);
    }
}
