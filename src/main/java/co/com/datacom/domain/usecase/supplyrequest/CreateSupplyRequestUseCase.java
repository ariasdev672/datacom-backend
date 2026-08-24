package co.com.datacom.domain.usecase.supplyrequest;

import co.com.datacom.domain.models.shared.exceptions.BusinessException;
import co.com.datacom.domain.models.supplyrequest.SupplyRequest;
import co.com.datacom.domain.models.supplyrequest.gateway.SupplyRequestRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Calendar;
import java.util.UUID;

@RequiredArgsConstructor
public class CreateSupplyRequestUseCase {
    private static final Logger log = LoggerFactory.getLogger(CreateSupplyRequestUseCase.class);
    private final SupplyRequestRepository repository;

    public SupplyRequest execute(SupplyRequest request) {
        log.info("Iniciando creación de Solicitud de Abastecimiento");
        
        // Lógica Asimov (Validaciones)
        validateRequest(request);

        // Generar IDs
        request.setId(UUID.randomUUID().toString());
        request.setCreatedAt(Calendar.getInstance());
        request.setUpdatedAt(Calendar.getInstance());
        request.setEstado("PENDIENTE");
        
        if (request.getProyectos() != null) {
            request.getProyectos().forEach(p -> {
                p.setId(UUID.randomUUID().toString());
                p.setRequestId(request.getId());
                if (p.getProductosServicios() != null) {
                    p.getProductosServicios().forEach(prod -> {
                        prod.setId(UUID.randomUUID().toString());
                        prod.setProjectId(p.getId());
                    });
                }
            });
        }

        request.addHistory("PENDIENTE", "Solicitud creada inicialmente.");
        return repository.save(request);
    }

    private void validateRequest(SupplyRequest request) {
        if (request.getProyectos() == null || request.getProyectos().isEmpty()) {
            throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
        }
        if (request.getNombreOrden() == null || request.getNombreOrden().trim().isEmpty()) {
            throw BusinessException.Type.INVALID_SOLICITUD_INITIAL_DATA.build();
        }
        if (request.getSubdireccion() == null || request.getSubdireccion().trim().isEmpty()) {
            throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
        }
    }
}
