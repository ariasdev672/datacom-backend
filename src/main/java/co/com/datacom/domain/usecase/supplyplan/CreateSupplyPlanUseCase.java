package co.com.datacom.domain.usecase.supplyplan;

import co.com.datacom.domain.models.shared.exceptions.BusinessException;
import co.com.datacom.domain.models.supplyplan.SupplyPlan;
import co.com.datacom.domain.models.supplyplan.SupplyPlanItem;
import co.com.datacom.domain.models.supplyplan.SupplyPlanStatus;
import co.com.datacom.domain.models.supplyplan.gateway.SupplyPlanRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.util.Calendar;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Caso de uso para crear un plan de abastecimiento
 */
@RequiredArgsConstructor
public class CreateSupplyPlanUseCase {
    private static final Logger log = LoggerFactory.getLogger(CreateSupplyPlanUseCase.class);
    private final SupplyPlanRepository repository;

    /**
     * Crea un nuevo plan de abastecimiento
     */
    public SupplyPlan execute(CreateSupplyPlanCommand command) {
        log.info("Creando plan de abastecimiento para el año: {}", command.getYear());
        
        validateCommand(command);

        // Generar ID del plan
        String planId = generatePlanId(command.getOwnerId(), command.getYear());

        // Generar IDs para los items si existen
        List<SupplyPlanItem> itemsWithIds = null;
        if (command.getItems() != null && !command.getItems().isEmpty()) {
            itemsWithIds = command.getItems().stream()
                    .map(item -> item.toBuilder()
                            .id(generateItemId(planId))
                            .planId(planId)
                            .usedBudget(BigDecimal.ZERO)
                            .active(true)
                            .build())
                    .collect(Collectors.toList());
        }
        
        SupplyPlan supplyPlan = SupplyPlan.builder()
                .id(planId)
                .name(command.getName())
                .description(command.getDescription())
                .ownerId(command.getOwnerId())
                .year(command.getYear())
                .status(SupplyPlanStatus.DRAFT)
                .startDate(command.getStartDate())
                .endDate(command.getEndDate())
                .items(itemsWithIds)
                .createdAt(Calendar.getInstance())
                .updatedAt(Calendar.getInstance())
                .build();

        SupplyPlan savedPlan = repository.save(supplyPlan);
        log.info("Plan de abastecimiento creado exitosamente: {}", savedPlan.getId());
        
        return savedPlan;
    }

    private void validateCommand(CreateSupplyPlanCommand command) {
        if (command.getName() == null || command.getName().trim().isEmpty()) {
            log.error("El nombre del plan es requerido");
            throw new IllegalArgumentException("El nombre del plan es requerido.");
        }

        if (command.getYear() <= 0) {
            log.error("El año del plan debe ser válido");
            throw new IllegalArgumentException("El año del plan debe ser válido.");
        }

        if (repository.existsByNameAndYear(command.getName().trim(), command.getYear())) {
            log.error("Ya existe un plan identificado como '{}' para el año {}", command.getName(), command.getYear());
            throw new IllegalArgumentException(
                    "Ya existe un plan de abastecimiento con el nombre '" + command.getName().trim()
                            + "' en el año " + command.getYear() + ". Elija un nombre diferente.");
        }

        if (command.getOwnerId() == null || command.getOwnerId().trim().isEmpty()) {
            log.error("El propietario del plan es requerido");
            throw new IllegalArgumentException("El líder del plan es requerido.");
        }

        if (command.getStartDate() == null || command.getEndDate() == null) {
            log.error("Las fechas de inicio y fin son requeridas");
            throw new IllegalArgumentException("Las fechas de inicio y fin son requeridas.");
        }

        if (command.getStartDate().after(command.getEndDate())) {
            log.error("La fecha de inicio no puede ser posterior a la fecha de fin");
            throw new IllegalArgumentException("La fecha final debe ser posterior a la fecha de inicio.");
        }

        // Informativo: Verificar planes existentes del mismo líder en el año
        var existingPlans = repository.findByOwnerId(command.getOwnerId());
        long activePlanCount = existingPlans.stream()
                .filter(plan -> plan.getYear() == command.getYear() && plan.isActive())
                .count();
        
        if (activePlanCount > 0) {
            log.info("El líder {} ya cuenta con {} plan(es) activo(s) en el {}. Se creará un plan adicional.",
                    command.getOwnerId(), activePlanCount, command.getYear());
        }
    }

    private String generatePlanId(String ownerId, int year) {
        return UUID.randomUUID().toString();
    }

    private String generateItemId(String planId) {
        return UUID.randomUUID().toString();
    }

    /**
     * Comando para crear un plan de abastecimiento
     */
    public static class CreateSupplyPlanCommand {
        private final String name;
        private final String description;
        private final String ownerId;
        private final int year;
        private final Calendar startDate;
        private final Calendar endDate;
        private final java.util.List<co.com.datacom.domain.models.supplyplan.SupplyPlanItem> items;

        public CreateSupplyPlanCommand(String name, String description, String ownerId, int year,
                                     Calendar startDate, Calendar endDate,
                                     java.util.List<co.com.datacom.domain.models.supplyplan.SupplyPlanItem> items) {
            this.name = name;
            this.description = description;
            this.ownerId = ownerId;
            this.year = year;
            this.startDate = startDate;
            this.endDate = endDate;
            this.items = items;
        }

        // Getters
        public String getName() { return name; }
        public String getDescription() { return description; }
        public String getOwnerId() { return ownerId; }
        public int getYear() { return year; }
        public Calendar getStartDate() { return startDate; }
        public Calendar getEndDate() { return endDate; }
        public java.util.List<co.com.datacom.domain.models.supplyplan.SupplyPlanItem> getItems() { return items; }
    }
} 