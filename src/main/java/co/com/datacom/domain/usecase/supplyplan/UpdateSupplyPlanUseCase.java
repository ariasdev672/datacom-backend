package co.com.datacom.domain.usecase.supplyplan;

import co.com.datacom.domain.models.shared.exceptions.BusinessException;
import co.com.datacom.domain.models.supplyplan.SupplyPlan;
import co.com.datacom.domain.models.supplyplan.SupplyPlanStatus;
import co.com.datacom.domain.models.supplyplan.gateway.SupplyPlanRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Calendar;
import java.util.Optional;

/**
 * Caso de uso para actualizar un plan de abastecimiento
 */
@RequiredArgsConstructor
public class UpdateSupplyPlanUseCase {
    private static final Logger log = LoggerFactory.getLogger(UpdateSupplyPlanUseCase.class);
    private final SupplyPlanRepository repository;

    /**
     * Actualiza un plan de abastecimiento
     */
    public SupplyPlan execute(String planId, UpdateSupplyPlanCommand command) {
        log.info("Actualizando plan de abastecimiento: {}", planId);
        
        Optional<SupplyPlan> existingPlanOpt = repository.findById(planId);
        if (existingPlanOpt.isEmpty()) {
            log.error("Plan de abastecimiento no encontrado: {}", planId);
            throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
        }
        
        SupplyPlan existingPlan = existingPlanOpt.get();
        validateUpdate(existingPlan, command);
        
        SupplyPlan updatedPlan = existingPlan.toBuilder()
                .name(command.getName() != null ? command.getName() : existingPlan.getName())
                .description(command.getDescription() != null ? command.getDescription() : existingPlan.getDescription())
                .startDate(command.getStartDate() != null ? command.getStartDate() : existingPlan.getStartDate())
                .endDate(command.getEndDate() != null ? command.getEndDate() : existingPlan.getEndDate())
                .status(command.getStatus() != null ? command.getStatus() : existingPlan.getStatus())
                .updatedAt(Calendar.getInstance())
                .build();
        
        SupplyPlan savedPlan = repository.save(updatedPlan);
        log.info("Plan de abastecimiento actualizado exitosamente: {}", savedPlan.getId());
        
        return savedPlan;
    }

    private void validateUpdate(SupplyPlan existingPlan, UpdateSupplyPlanCommand command) {
        if (!existingPlan.canBeModified()) {
            log.error("No se puede modificar el plan {} en estado {}", 
                    existingPlan.getId(), existingPlan.getStatus());
            throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
        }

        if (command.getStartDate() != null && command.getEndDate() != null) {
            if (command.getStartDate().after(command.getEndDate())) {
                log.error("La fecha de inicio no puede ser posterior a la fecha de fin");
                throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
            }
        }

        if (command.getStatus() != null) {
            validateStatusTransition(existingPlan.getStatus(), command.getStatus());
        }
    }

    private void validateStatusTransition(SupplyPlanStatus currentStatus, SupplyPlanStatus newStatus) {
        // Validar transiciones de estado permitidas
        if (currentStatus == SupplyPlanStatus.DRAFT) {
            if (newStatus != SupplyPlanStatus.ACTIVE && newStatus != SupplyPlanStatus.CANCELLED) {
                log.error("Transición de estado no permitida: {} -> {}", currentStatus, newStatus);
                throw BusinessException.Type.INVALID_STATUS_TRANSITION.build();
            }
        } else if (currentStatus == SupplyPlanStatus.ACTIVE) {
            if (newStatus != SupplyPlanStatus.INACTIVE && newStatus != SupplyPlanStatus.COMPLETED) {
                log.error("Transición de estado no permitida: {} -> {}", currentStatus, newStatus);
                throw BusinessException.Type.INVALID_STATUS_TRANSITION.build();
            }
        } else if (currentStatus == SupplyPlanStatus.PENDING) {
            // Desde PENDING permitimos pasar a ACTIVE, CANCELLED, PENDING_AUTHORIZATION o REJECTED
            if (newStatus != SupplyPlanStatus.ACTIVE && newStatus != SupplyPlanStatus.CANCELLED
                    && newStatus != SupplyPlanStatus.PENDING_AUTHORIZATION && newStatus != SupplyPlanStatus.REJECTED) {
                log.error("Transición de estado no permitida: {} -> {}", currentStatus, newStatus);
                throw BusinessException.Type.INVALID_STATUS_TRANSITION.build();
            }
        } else {
            log.error("No se puede cambiar el estado de un plan en estado: {}", currentStatus);
            throw BusinessException.Type.INVALID_STATUS_TRANSITION.build();
        }
    }

    /**
     * Comando para actualizar un plan de abastecimiento
     */
    public static class UpdateSupplyPlanCommand {
        private final String name;
        private final String description;
        private final Calendar startDate;
        private final Calendar endDate;
        private final SupplyPlanStatus status;

        public UpdateSupplyPlanCommand(String name, String description, Calendar startDate, 
                                     Calendar endDate, SupplyPlanStatus status) {
            this.name = name;
            this.description = description;
            this.startDate = startDate;
            this.endDate = endDate;
            this.status = status;
        }

        // Getters
        public String getName() { return name; }
        public String getDescription() { return description; }
        public Calendar getStartDate() { return startDate; }
        public Calendar getEndDate() { return endDate; }
        public SupplyPlanStatus getStatus() { return status; }
    }
} 