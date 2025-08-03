package co.com.datacom.domain.usecase.supplyplan;

import co.com.datacom.domain.models.shared.exceptions.BusinessException;
import co.com.datacom.domain.models.supplyplan.SupplyPlan;
import co.com.datacom.domain.models.supplyplan.gateway.SupplyPlanRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Optional;

/**
 * Caso de uso para eliminar un plan de abastecimiento
 */
@RequiredArgsConstructor
public class DeleteSupplyPlanUseCase {
    private static final Logger log = LoggerFactory.getLogger(DeleteSupplyPlanUseCase.class);
    private final SupplyPlanRepository repository;

    /**
     * Elimina un plan de abastecimiento
     */
    public void execute(String planId) {
        log.info("Eliminando plan de abastecimiento: {}", planId);
        
        Optional<SupplyPlan> planOpt = repository.findById(planId);
        if (planOpt.isEmpty()) {
            log.error("Plan de abastecimiento no encontrado: {}", planId);
            throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
        }
        
        SupplyPlan plan = planOpt.get();
        validatePlanCanBeDeleted(plan);
        
        // Eliminar todos los items del plan primero
        var items = repository.findItemsByPlanId(planId);
        for (var item : items) {
            repository.deleteItemById(item.getId());
        }
        
        // Eliminar el plan
        repository.deleteById(planId);
        log.info("Plan de abastecimiento eliminado exitosamente: {}", planId);
    }

    private void validatePlanCanBeDeleted(SupplyPlan plan) {
        // Solo se pueden eliminar planes en estado DRAFT o CANCELLED
        if (plan.getStatus() != co.com.datacom.domain.models.supplyplan.SupplyPlanStatus.DRAFT &&
            plan.getStatus() != co.com.datacom.domain.models.supplyplan.SupplyPlanStatus.CANCELLED) {
            log.error("No se puede eliminar el plan {} en estado {}", 
                    plan.getId(), plan.getStatus());
            throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
        }
        
        // Verificar que no tenga presupuesto usado
        if (plan.getUsedBudget().compareTo(java.math.BigDecimal.ZERO) > 0) {
            log.error("No se puede eliminar el plan {} que tiene presupuesto usado: {}", 
                    plan.getId(), plan.getUsedBudget());
            throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
        }
    }
} 