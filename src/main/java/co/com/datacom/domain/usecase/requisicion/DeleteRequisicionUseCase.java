package co.com.datacom.domain.usecase.requisicion;

import co.com.datacom.domain.models.requisicion.gateway.RequisicionRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class DeleteRequisicionUseCase {

    private final RequisicionRepository repository;

    public void execute(String id) {
        repository.deleteById(id);
    }
}
