package co.com.datacom.domain.usecase.supplyorder;

import co.com.datacom.domain.models.supplyorder.SupplyOrder;
import co.com.datacom.domain.models.supplyorder.gateway.SupplyOrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

@Slf4j
@RequiredArgsConstructor
public class GetSupplyOrdersForApprovalUseCase {
    private final SupplyOrderRepository supplyOrderRepository;

    public List<SupplyOrder> execute(String approverUserId) {
        log.info("Obteniendo solicitudes de abastecimiento pendientes de aprobación para el usuario: {}", approverUserId);
        
        if (approverUserId == null || approverUserId.trim().isEmpty()) {
            log.warn("El ID del usuario aprobador no puede ser nulo o vacío");
            throw new IllegalArgumentException("El ID del usuario aprobador es requerido");
        }
        
        List<SupplyOrder> supplyOrders = supplyOrderRepository.findByApproverUserId(approverUserId);
        log.info("Se encontraron {} solicitudes pendientes de aprobación para el usuario: {}", supplyOrders.size(), approverUserId);
        
        return supplyOrders;
    }
} 