package co.com.datacom.domain.usecase.supplyrequest;

import co.com.datacom.domain.models.shared.exceptions.BusinessException;
import co.com.datacom.domain.models.supplyrequest.SupplyRequest;
import co.com.datacom.domain.models.supplyrequest.gateway.SupplyRequestRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RequiredArgsConstructor
public class UpdateSupplyRequestStatusUseCase {
    private static final Logger log = LoggerFactory.getLogger(UpdateSupplyRequestStatusUseCase.class);
    private final SupplyRequestRepository repository;

    public SupplyRequest execute(String id, String newStatus, java.util.List<String> encargados) {
        log.info("Actualizando estado de Solicitud de Abastecimiento {} a {} con {} encargados", id, newStatus, 
                encargados != null ? encargados.size() : 0);
        
        SupplyRequest request = repository.findById(id)
                .orElseThrow(() -> BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build()); // ID no encontrado
        
        request.setEstado(newStatus);
        if (encargados != null) {
            request.setEncargados(encargados);
        }
        request.addHistory(newStatus, "Cambio de estado en el proceso de aprobación.");
        return repository.save(request);
    }

    public SupplyRequest executeReturn(String id, String nota) {
        log.info("Devolviendo Solicitud de Abastecimiento {} con nota: {}", id, nota);
        
        SupplyRequest request = repository.findById(id)
                .orElseThrow(() -> BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build());
        
        request.devolver(nota);
        return repository.save(request);
    }
}
