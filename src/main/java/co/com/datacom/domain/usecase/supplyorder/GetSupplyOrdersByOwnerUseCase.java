package co.com.datacom.domain.usecase.supplyorder;

import co.com.datacom.domain.models.supplyorder.SupplyOrder;
import co.com.datacom.domain.models.supplyorder.gateway.SupplyOrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

@Slf4j
@RequiredArgsConstructor
public class GetSupplyOrdersByOwnerUseCase {
    private final SupplyOrderRepository supplyOrderRepository;

    public List<SupplyOrder> execute(String ownerUserId) {
        log.info("Obteniendo solicitudes de abastecimiento para el usuario: {}", ownerUserId);
        
        if (ownerUserId == null || ownerUserId.trim().isEmpty()) {
            log.warn("El ID del usuario no puede ser nulo o vacío");
            throw new IllegalArgumentException("El ID del usuario es requerido");
        }
        
        List<SupplyOrder> supplyOrders = supplyOrderRepository.findByOwnerUserId(ownerUserId);
        log.info("Se encontraron {} solicitudes para el usuario: {}", supplyOrders.size(), ownerUserId);
        
        return supplyOrders;
    }
} 