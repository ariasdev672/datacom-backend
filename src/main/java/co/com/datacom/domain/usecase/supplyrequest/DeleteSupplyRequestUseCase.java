package co.com.datacom.domain.usecase.supplyrequest;

import co.com.datacom.domain.models.supplyrequest.gateway.SupplyRequestRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RequiredArgsConstructor
public class DeleteSupplyRequestUseCase {
    private static final Logger log = LoggerFactory.getLogger(DeleteSupplyRequestUseCase.class);
    private final SupplyRequestRepository repository;

    public void execute(String id) {
        log.info("Eliminando Solicitud de Abastecimiento {}", id);
        repository.deleteById(id);
    }
}
