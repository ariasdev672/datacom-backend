package co.com.datacom.domain.usecase.supplyorder;

import co.com.datacom.domain.models.supplyorder.SupplyOrder;
import co.com.datacom.domain.models.supplyorder.gateway.SupplyOrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Caso de uso para obtener una orden de suministro por su ID
 */
@Slf4j
@RequiredArgsConstructor
public class GetSupplyOrderByIdUseCase {
    private final SupplyOrderRepository supplyOrderRepository;

    /**
     * Obtiene una orden de suministro por su ID
     * 
     * @param orderId El ID de la orden de suministro
     * @return La orden de suministro encontrada
     * @throws IllegalArgumentException si el ID es nulo, vacío o la orden no existe
     */
    public SupplyOrder execute(String orderId) {
        log.info("Obteniendo supply order con ID: {}", orderId);

        if (orderId == null || orderId.trim().isEmpty()) {
            log.warn("El ID de la orden no puede ser nulo o vacío");
            throw new IllegalArgumentException("El ID de la orden es requerido");
        }

        try {
            SupplyOrder supplyOrder = supplyOrderRepository.findById(orderId);
            log.info("Supply order encontrada exitosamente: {}", orderId);
            return supplyOrder;
        } catch (IllegalArgumentException e) {
            log.warn("Supply order no encontrada con ID: {}", orderId);
            throw e;
        } catch (Exception e) {
            log.error("Error al obtener supply order: {}, error: {}", orderId, e.getMessage());
            throw new RuntimeException("Error interno al obtener la orden de suministro", e);
        }
    }
}