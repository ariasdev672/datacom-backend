package co.com.datacom.domain.usecase.supplyorder;

import co.com.datacom.domain.models.supplyorder.gateway.SupplyOrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.Date;

@Slf4j
@RequiredArgsConstructor
public class RejectSupplyOrderUseCase {
    private final SupplyOrderRepository supplyOrderRepository;

    public void execute(String orderId, String approverId, String rejectionReason) {
        log.info("Ejecutando rechazo de supply order: orderId={}, approverId={}", orderId, approverId);
        
        // Validar parámetros de entrada
        if (orderId == null || orderId.trim().isEmpty()) {
            throw new IllegalArgumentException("El ID de la orden es requerido");
        }
        if (approverId == null || approverId.trim().isEmpty()) {
            throw new IllegalArgumentException("El ID del aprobador es requerido");
        }
        if (rejectionReason == null || rejectionReason.trim().isEmpty()) {
            throw new IllegalArgumentException("El motivo del rechazo es requerido");
        }
        if (rejectionReason.length() > 500) {
            throw new IllegalArgumentException("El motivo del rechazo no puede exceder 500 caracteres");
        }
        
        try {
            // Rechazar la solicitud (approved=false, rejectionReason=provided)
            supplyOrderRepository.updateSupplyOrderApprover(orderId, approverId, false, new Date(), rejectionReason.trim());
            
            log.info("Supply order rechazada exitosamente: orderId={}, approverId={}", orderId, approverId);
        } catch (Exception e) {
            log.error("Error al rechazar supply order: orderId={}, approverId={}, error={}", orderId, approverId, e.getMessage());
            throw e;
        }
    }
} 