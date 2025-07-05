package co.com.datacom.domain.usecase.supplyorder;

import co.com.datacom.domain.models.supplyorder.gateway.SupplyOrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.Date;

@Slf4j
@RequiredArgsConstructor
public class ApproveSupplyOrderUseCase {
    private final SupplyOrderRepository supplyOrderRepository;

    public void execute(String orderId, String approverId) {
        log.info("Ejecutando aprobación de supply order: orderId={}, approverId={}", orderId, approverId);
        
        // Validar parámetros de entrada
        if (orderId == null || orderId.trim().isEmpty()) {
            throw new IllegalArgumentException("El ID de la orden es requerido");
        }
        if (approverId == null || approverId.trim().isEmpty()) {
            throw new IllegalArgumentException("El ID del aprobador es requerido");
        }
        
        try {
            // Aprobar la solicitud (approved=true, rejectionReason=null)
            supplyOrderRepository.updateSupplyOrderApprover(orderId, approverId, true, new Date(), null);
            
            log.info("Supply order aprobada exitosamente: orderId={}, approverId={}", orderId, approverId);
        } catch (Exception e) {
            log.error("Error al aprobar supply order: orderId={}, approverId={}, error={}", orderId, approverId, e.getMessage());
            throw e;
        }
    }
} 