package co.com.datacom.domain.usecase.requisicion;

import co.com.datacom.domain.models.requisicion.Requisicion;
import co.com.datacom.domain.models.requisicion.RequisicionStatus;
import co.com.datacom.domain.models.requisicion.gateway.RequisicionRepository;
import lombok.RequiredArgsConstructor;

import java.util.List;

/**
 * Returns all requisiciones, optionally filtered by status.
 */
@RequiredArgsConstructor
public class GetAllRequisicionesUseCase {

    private final RequisicionRepository repository;

    public List<Requisicion> execute(RequisicionStatus status) {
        if (status != null) {
            return repository.findAllByStatus(status);
        }
        return repository.findAll();
    }
}
