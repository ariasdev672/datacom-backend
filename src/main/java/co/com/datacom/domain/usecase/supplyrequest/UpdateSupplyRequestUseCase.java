package co.com.datacom.domain.usecase.supplyrequest;

import co.com.datacom.domain.models.shared.exceptions.BusinessException;
import co.com.datacom.domain.models.supplyrequest.SupplyRequest;
import co.com.datacom.domain.models.supplyrequest.gateway.SupplyRequestRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RequiredArgsConstructor
public class UpdateSupplyRequestUseCase {
    private static final Logger log = LoggerFactory.getLogger(UpdateSupplyRequestUseCase.class);
    private final SupplyRequestRepository repository;

    public SupplyRequest execute(String id, SupplyRequest requestUpdate) {
        log.info("Actualizando solicitud de abastecimiento: {}", id);
        
        SupplyRequest existing = repository.findById(id)
                .orElseThrow(() -> BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build());

        requestUpdate.setId(id);

        if (requestUpdate.getNombreOrden() != null
                && !requestUpdate.getNombreOrden().trim().isEmpty()) {
            requestUpdate.setNombreOrden(requestUpdate.getNombreOrden().trim());
        } else if (existing.getNombreOrden() != null && !existing.getNombreOrden().trim().isEmpty()) {
            requestUpdate.setNombreOrden(existing.getNombreOrden());
        }

        // Mantener el estado original si no se envía uno nuevo
        if (requestUpdate.getEstado() == null) {
            requestUpdate.setEstado(existing.getEstado());
        }
        
        // Asegurar IDs para proyectos y productos (por si vienen nuevos o sin ID)
        if (requestUpdate.getProyectos() != null) {
            requestUpdate.getProyectos().forEach(p -> {
                if (p.getId() == null || p.getId().isEmpty()) {
                    p.setId(java.util.UUID.randomUUID().toString());
                }
                if (p.getProductosServicios() != null) {
                    p.getProductosServicios().forEach(prod -> {
                        if (prod.getId() == null || prod.getId().isEmpty()) {
                            prod.setId(java.util.UUID.randomUUID().toString());
                        }
                    });
                }
            });
        }
        
        // Mantener el historial previo
        requestUpdate.setHistorial(existing.getHistorial());
        
        // Registrar evento de edición
        requestUpdate.addHistory(requestUpdate.getEstado(), "Solicitud editada por el usuario (modificación de datos generales/proyectos).");
        
        return repository.save(requestUpdate);
    }
}
