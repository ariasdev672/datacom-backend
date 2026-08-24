package co.com.datacom.domain.usecase.supplyrequest;

import co.com.datacom.domain.models.shared.exceptions.BusinessException;
import co.com.datacom.domain.models.supplyrequest.SupplyRequest;
import co.com.datacom.domain.models.supplyrequest.gateway.SupplyRequestRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Calendar;

@RequiredArgsConstructor
public class UpdateSupplyRequestOrderNameUseCase {
    private static final Logger log = LoggerFactory.getLogger(UpdateSupplyRequestOrderNameUseCase.class);
    private final SupplyRequestRepository repository;

    public SupplyRequest execute(String id, String nombreOrden) {
        log.info("Actualizando nombre de orden para solicitud: {}", id);

        if (nombreOrden == null || nombreOrden.trim().isEmpty()) {
            throw BusinessException.Type.INVALID_SOLICITUD_INITIAL_DATA.build();
        }

        SupplyRequest existing = repository.findById(id)
                .orElseThrow(() -> BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build());

        String trimmed = nombreOrden.trim();
        existing.setNombreOrden(trimmed);
        existing.setUpdatedAt(Calendar.getInstance());
        existing.addHistory(existing.getEstado(), "Nombre de la orden actualizado a: " + trimmed);

        return repository.save(existing);
    }
}
