package co.com.datacom.domain.usecase.supplyplan;

import co.com.datacom.domain.models.shared.exceptions.BusinessException;
import co.com.datacom.domain.models.supplyplan.SupplyPlan;
import co.com.datacom.domain.models.supplyplan.SupplyPlanItem;
import co.com.datacom.domain.models.supplyplan.gateway.SupplyPlanRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.util.Calendar;
import java.util.List;
import java.util.Optional;

/**
 * Caso de uso para gestionar items de planes de abastecimiento
 */
@RequiredArgsConstructor
public class ManageSupplyPlanItemsUseCase {
    private static final Logger log = LoggerFactory.getLogger(ManageSupplyPlanItemsUseCase.class);
    private final SupplyPlanRepository repository;

    /**
     * Agrega un item a un plan
     */
    public SupplyPlanItem addItem(String planId, AddPlanItemCommand command) {
        log.info("Agregando item al plan: {}", planId);
        
        Optional<SupplyPlan> planOpt = repository.findById(planId);
        if (planOpt.isEmpty()) {
            log.error("Plan de abastecimiento no encontrado: {}", planId);
            throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
        }
        
        SupplyPlan plan = planOpt.get();
        validatePlanCanBeModified(plan);
        validateItemDates(plan, command.getStartDate(), command.getEndDate());
        
        SupplyPlanItem newItem = SupplyPlanItem.builder()
                .id(generateItemId(planId))
                .planId(planId)
                .name(command.getName())
                .description(command.getDescription())
                .totalBudget(command.getTotalBudget())
                .usedBudget(BigDecimal.ZERO)
                .startDate(command.getStartDate())
                .endDate(command.getEndDate())
                .active(true)
                .build();
        
        SupplyPlanItem savedItem = repository.saveItem(newItem);
        log.info("Item agregado exitosamente al plan: {}", savedItem.getId());
        
        return savedItem;
    }

    /**
     * Actualiza un item de un plan
     */
    public SupplyPlanItem updateItem(String planId, String itemId, UpdatePlanItemCommand command) {
        log.info("Actualizando item {} del plan: {}", itemId, planId);
        
        Optional<SupplyPlanItem> itemOpt = repository.findItemById(itemId);
        if (itemOpt.isEmpty()) {
            log.error("Item de plan no encontrado: {}", itemId);
            throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
        }
        
        SupplyPlanItem existingItem = itemOpt.get();
        if (!existingItem.getPlanId().equals(planId)) {
            log.error("El item {} no pertenece al plan {}", itemId, planId);
            throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
        }
        
        Optional<SupplyPlan> planOpt = repository.findById(planId);
        if (planOpt.isEmpty()) {
            log.error("Plan de abastecimiento no encontrado: {}", planId);
            throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
        }
        
        SupplyPlan plan = planOpt.get();
        validatePlanCanBeModified(plan);
        
        if (command.getStartDate() != null && command.getEndDate() != null) {
            validateItemDates(plan, command.getStartDate(), command.getEndDate());
        }
        
        SupplyPlanItem updatedItem = existingItem.toBuilder()
                .name(command.getName() != null ? command.getName() : existingItem.getName())
                .description(command.getDescription() != null ? command.getDescription() : existingItem.getDescription())
                .totalBudget(command.getTotalBudget() != null ? command.getTotalBudget() : existingItem.getTotalBudget())
                .startDate(command.getStartDate() != null ? command.getStartDate() : existingItem.getStartDate())
                .endDate(command.getEndDate() != null ? command.getEndDate() : existingItem.getEndDate())
                .active(command.getActive() != null ? command.getActive() : existingItem.isActive())
                .build();
        
        SupplyPlanItem savedItem = repository.saveItem(updatedItem);
        log.info("Item actualizado exitosamente: {}", savedItem.getId());
        
        return savedItem;
    }

    /**
     * Elimina un item de un plan
     */
    public void deleteItem(String planId, String itemId) {
        log.info("Eliminando item {} del plan: {}", itemId, planId);
        
        Optional<SupplyPlanItem> itemOpt = repository.findItemById(itemId);
        if (itemOpt.isEmpty()) {
            log.error("Item de plan no encontrado: {}", itemId);
            throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
        }
        
        SupplyPlanItem item = itemOpt.get();
        if (!item.getPlanId().equals(planId)) {
            log.error("El item {} no pertenece al plan {}", itemId, planId);
            throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
        }
        
        if (item.getUsedBudget().compareTo(BigDecimal.ZERO) > 0) {
            log.error("No se puede eliminar un item que tiene presupuesto usado: {}", itemId);
            throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
        }
        
        repository.deleteItemById(itemId);
        log.info("Item eliminado exitosamente: {}", itemId);
    }

    /**
     * Obtiene todos los items de un plan
     */
    public List<SupplyPlanItem> getItemsByPlanId(String planId) {
        log.info("Obteniendo items del plan: {}", planId);
        return repository.findItemsByPlanId(planId);
    }

    /**
     * Obtiene items activos de un plan
     */
    public List<SupplyPlanItem> getActiveItemsByPlanId(String planId) {
        log.info("Obteniendo items activos del plan: {}", planId);
        return repository.findActiveItemsByPlanId(planId);
    }

    private void validatePlanCanBeModified(SupplyPlan plan) {
        if (!plan.canBeModified()) {
            log.error("No se puede modificar el plan {} en estado {}", 
                    plan.getId(), plan.getStatus());
            throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
        }
    }

    private void validateItemDates(SupplyPlan plan, Calendar startDate, Calendar endDate) {
        if (startDate.after(endDate)) {
            log.error("La fecha de inicio del item no puede ser posterior a la fecha de fin");
            throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
        }
        
        if (startDate.before(plan.getStartDate()) || endDate.after(plan.getEndDate())) {
            log.error("Las fechas del item deben estar dentro del período del plan");
            throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
        }
    }

    private String generateItemId(String planId) {
        return String.format("%s-ITEM-%d", planId, System.currentTimeMillis());
    }

    /**
     * Comando para agregar un item a un plan
     */
    public static class AddPlanItemCommand {
        private final String name;
        private final String description;
        private final BigDecimal totalBudget;
        private final Calendar startDate;
        private final Calendar endDate;

        public AddPlanItemCommand(String name, String description, BigDecimal totalBudget,
                                Calendar startDate, Calendar endDate) {
            this.name = name;
            this.description = description;
            this.totalBudget = totalBudget;
            this.startDate = startDate;
            this.endDate = endDate;
        }

        // Getters
        public String getName() { return name; }
        public String getDescription() { return description; }
        public BigDecimal getTotalBudget() { return totalBudget; }
        public Calendar getStartDate() { return startDate; }
        public Calendar getEndDate() { return endDate; }
    }

    /**
     * Comando para actualizar un item de un plan
     */
    public static class UpdatePlanItemCommand {
        private final String name;
        private final String description;
        private final BigDecimal totalBudget;
        private final Calendar startDate;
        private final Calendar endDate;
        private final Boolean active;

        public UpdatePlanItemCommand(String name, String description, BigDecimal totalBudget,
                                   Calendar startDate, Calendar endDate, Boolean active) {
            this.name = name;
            this.description = description;
            this.totalBudget = totalBudget;
            this.startDate = startDate;
            this.endDate = endDate;
            this.active = active;
        }

        // Getters
        public String getName() { return name; }
        public String getDescription() { return description; }
        public BigDecimal getTotalBudget() { return totalBudget; }
        public Calendar getStartDate() { return startDate; }
        public Calendar getEndDate() { return endDate; }
        public Boolean getActive() { return active; }
    }
} 