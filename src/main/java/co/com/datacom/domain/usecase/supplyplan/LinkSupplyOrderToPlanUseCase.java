package co.com.datacom.domain.usecase.supplyplan;

import co.com.datacom.domain.models.shared.exceptions.BusinessException;
import co.com.datacom.domain.models.supplyplan.SupplyPlanItem;
import co.com.datacom.domain.models.supplyplan.gateway.SupplyPlanRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.util.Optional;

/**
 * Caso de uso para vincular órdenes de suministro con items de planes de abastecimiento
 */
@RequiredArgsConstructor
public class LinkSupplyOrderToPlanUseCase {
    private static final Logger log = LoggerFactory.getLogger(LinkSupplyOrderToPlanUseCase.class);
    private final SupplyPlanRepository repository;

    /**
     * Actualiza el presupuesto usado de un item de plan
     */
    public SupplyPlanItem updateItemUsedBudget(String itemId, BigDecimal amount) {
        log.info("Actualizando presupuesto usado del item: {} con monto: {}", itemId, amount);
        
        Optional<SupplyPlanItem> itemOpt = repository.findItemById(itemId);
        if (itemOpt.isEmpty()) {
            log.error("Item de plan no encontrado: {}", itemId);
            throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
        }
        
        SupplyPlanItem item = itemOpt.get();
        
        // Validar que el item esté activo
        if (!item.isActive()) {
            log.error("No se puede actualizar el presupuesto de un item inactivo: {}", itemId);
            throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
        }
        
        // Validar que el monto no exceda el presupuesto disponible
        BigDecimal newUsedBudget = item.getUsedBudget().add(amount);
        if (newUsedBudget.compareTo(item.getTotalBudget()) > 0) {
            log.error("El monto excede el presupuesto disponible del item: {}", itemId);
            throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
        }
        
        SupplyPlanItem updatedItem = repository.updateItemUsedBudget(itemId, newUsedBudget);
        log.info("Presupuesto usado actualizado exitosamente para el item: {}", itemId);
        
        return updatedItem;
    }

    /**
     * Verifica si un item puede asignar el monto especificado
     */
    public boolean canAllocateAmount(String itemId, BigDecimal amount) {
        Optional<SupplyPlanItem> itemOpt = repository.findItemById(itemId);
        if (itemOpt.isEmpty()) {
            return false;
        }
        
        SupplyPlanItem item = itemOpt.get();
        return item.canAllocateAmount(amount);
    }

    /**
     * Verifica si una fecha está dentro del período válido de un item
     */
    public boolean isDateInValidPeriod(String itemId, java.util.Calendar date) {
        Optional<SupplyPlanItem> itemOpt = repository.findItemById(itemId);
        if (itemOpt.isEmpty()) {
            return false;
        }
        
        SupplyPlanItem item = itemOpt.get();
        return item.isDateInValidPeriod(date);
    }

    /**
     * Obtiene el presupuesto disponible de un item
     */
    public BigDecimal getAvailableBudget(String itemId) {
        Optional<SupplyPlanItem> itemOpt = repository.findItemById(itemId);
        if (itemOpt.isEmpty()) {
            return BigDecimal.ZERO;
        }
        
        SupplyPlanItem item = itemOpt.get();
        return item.getAvailableBudget();
    }
} 