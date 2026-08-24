package co.com.datacom.domain.usecase.services;

import co.com.datacom.domain.models.supplyplan.SupplyPlan;
import co.com.datacom.domain.models.supplyplan.gateway.SupplyPlanRepository;
import co.com.datacom.util.BusinessExceptionType;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Slf4j
@Component
@RequiredArgsConstructor
public class SupplyPlanValidator {

    private final SupplyPlanRepository supplyPlanRepository;

    public void validatePlanExists(SupplyPlan plan) {
        if (plan == null) {
            throw BusinessExceptionType.INVALID_PARAMETER.build("El plan de abastecimiento no puede ser nulo");
        }

        if (supplyPlanRepository.findById(plan.getId()).isEmpty()) {
            throw BusinessExceptionType.RESOURCE_NOT_FOUND.build(
                    String.format("Plan de abastecimiento con ID %s no existe", plan.getId())
            );
        }
    }

    public void validateNoActiveDependencies(SupplyPlan plan) {
        if (plan.getUsedBudget().compareTo(BigDecimal.ZERO) > 0) {
            log.warn("Plan {} tiene presupuesto usado: {}", plan.getId(), plan.getUsedBudget());
            throw BusinessExceptionType.INVALID_STATE.build(
                    "No se puede eliminar el plan porque tiene presupuesto usado"
            );
        }
    }

    public void validateNoPendingOperations(SupplyPlan plan) {
        if (plan.hasPendingApprovals()) {
            log.warn("Plan {} tiene aprobaciones pendientes", plan.getId());
            throw BusinessExceptionType.INVALID_STATE.build(
                    "No se puede eliminar el plan porque tiene aprobaciones pendientes"
            );
        }
    }
}
