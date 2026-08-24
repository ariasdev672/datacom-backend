package co.com.datacom.domain.usecase.supplyplan;

import co.com.datacom.domain.models.supplyplan.SupplyPlan;
import co.com.datacom.domain.models.supplyplan.SupplyPlanItem;
import co.com.datacom.domain.models.supplyplan.SupplyPlanStatus;
import co.com.datacom.domain.models.supplyplan.gateway.SupplyPlanRepository;
import co.com.datacom.domain.usecase.services.SupplyPlanAuditService;
import co.com.datacom.domain.usecase.services.SupplyPlanValidator;
import co.com.datacom.util.BusinessException;
import co.com.datacom.util.BusinessExceptionType;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;

import java.math.BigDecimal;
import java.util.List;

/**
 * Caso de uso para eliminar un plan de abastecimiento
 */
@Slf4j
@RequiredArgsConstructor
public class DeleteSupplyPlanUseCase {

    private final SupplyPlanRepository repository;
    private final SupplyPlanValidator validator;
    private final SupplyPlanAuditService auditService;

    private static final List<SupplyPlanStatus> DELETABLE_STATUSES = List.of(
            SupplyPlanStatus.DRAFT,
            SupplyPlanStatus.CANCELLED,
            SupplyPlanStatus.PENDING
    );

    /**
     * Elimina un plan de abastecimiento de forma segura
     *
     * @param planId Identificador del plan a eliminar
     * @throws BusinessException Si el plan no existe o no se puede eliminar
     */
    @Transactional
    public void execute(String planId) {
        log.info("Iniciando eliminación del plan de abastecimiento: {}", planId);

        try {
            SupplyPlan plan = findPlanOrThrow(planId);
            validatePlanDeletion(plan);

            deletePlanWithItems(plan);
            auditService.recordDeletion(plan, "Plan eliminado exitosamente");

            log.info("Plan de abastecimiento eliminado exitosamente: {}", planId);

        } catch (BusinessException e) {
            log.error("Error al eliminar plan {}: {}", planId, e.getMessage());
            throw e;
        } catch (Exception e) {
            log.error("Error inesperado al eliminar plan {}: {}", planId, e.getMessage(), e);
            throw BusinessExceptionType.INTERNAL_ERROR.build("Error al eliminar el plan de abastecimiento");
        }
    }

    private SupplyPlan findPlanOrThrow(String planId) {
        return repository.findById(planId)
                .orElseThrow(() -> {
                    log.warn("Plan de abastecimiento no encontrado: {}", planId);
                    return BusinessExceptionType.RESOURCE_NOT_FOUND.build(
                            String.format("Plan de abastecimiento con ID %s no encontrado", planId)
                    );
                });
    }

    private void validatePlanDeletion(SupplyPlan plan) {
        validator.validatePlanExists(plan);
        validateDeletableStatus(plan);
        validateNoUsedBudget(plan);
        validator.validateNoActiveDependencies(plan);
        validator.validateNoPendingOperations(plan);
    }

    private void validateDeletableStatus(SupplyPlan plan) {
        if (!DELETABLE_STATUSES.contains(plan.getStatus())) {
            log.warn("Intento de eliminar plan {} con estado no permitido: {}",
                    plan.getId(), plan.getStatus());
            throw BusinessExceptionType.INVALID_STATUS_TRANSITION.build(
                    String.format("No se puede eliminar el plan con estado '%s'. " +
                                    "Solo se permiten eliminar planes en estado: %s",
                            plan.getStatus(), DELETABLE_STATUSES)
            );
        }
    }

    private void validateNoUsedBudget(SupplyPlan plan) {
        if (plan.getUsedBudget() != null && plan.getUsedBudget().compareTo(BigDecimal.ZERO) > 0) {
            log.warn("Intento de eliminar plan {} con presupuesto usado: {}",
                    plan.getId(), plan.getUsedBudget());
            throw BusinessExceptionType.INVALID_AMOUNT_OR_DELIVERY_DATE.build(
                    String.format("No se puede eliminar el plan porque tiene presupuesto usado: %s",
                            plan.getUsedBudget())
            );
        }
    }

    @Transactional
    protected void deletePlanWithItems(SupplyPlan plan) {
        String planId = plan.getId();
        log.debug("Eliminando items asociados al plan: {}", planId);

        try {
            List<SupplyPlanItem> items = repository.findItemsByPlanId(planId);
            if (!items.isEmpty()) {
                log.debug("Eliminando {} items del plan {}", items.size(), planId);
                for (SupplyPlanItem item : items) {
                    repository.deleteItemById(item.getId());
                }
            }

            repository.deleteById(planId);
            log.debug("Plan eliminado de la base de datos: {}", planId);

        } catch (DataAccessException e) {
            log.error("Error de base de datos al eliminar plan {}: {}", planId, e.getMessage());
            throw BusinessExceptionType.DATABASE_ERROR.build("Error al eliminar el plan de la base de datos");
        }
    }
}
