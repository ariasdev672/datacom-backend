package co.com.datacom.domain.usecase.supplyplan;

import co.com.datacom.domain.models.supplyplan.SupplyPlan;
import co.com.datacom.domain.models.supplyplan.SupplyPlanItem;
import co.com.datacom.domain.models.supplyplan.gateway.SupplyPlanRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Optional;

/**
 * Caso de uso para obtener planes de abastecimiento
 */
@RequiredArgsConstructor
public class GetSupplyPlansUseCase {
    private static final Logger log = LoggerFactory.getLogger(GetSupplyPlansUseCase.class);
    private final SupplyPlanRepository repository;

    /**
     * Obtiene un plan por ID
     */
    public Optional<SupplyPlan> getById(String planId) {
        log.info("Buscando plan de abastecimiento con ID: {}", planId);
        return repository.findById(planId);
    }

    /**
     * Obtiene todos los planes de un propietario
     */
    public List<SupplyPlan> getByOwnerId(String ownerId) {
        log.info("Buscando planes de abastecimiento para el propietario: {}", ownerId);
        return repository.findByOwnerId(ownerId);
    }

    /**
     * Obtiene todos los planes de un año específico
     */
    public List<SupplyPlan> getByYear(int year) {
        log.info("Buscando planes de abastecimiento para el año: {}", year);
        return repository.findByYear(year);
    }

    /**
     * Obtiene todos los planes activos
     */
    public List<SupplyPlan> getActivePlans() {
        log.info("Buscando planes de abastecimiento activos");
        return repository.findActivePlans();
    }

    /**
     * Obtiene todos los planes (sin filtro de estado)
     */
    public List<SupplyPlan> getAllPlans() {
        log.info("Buscando todos los planes de abastecimiento");
        return repository.findAll();
    }

    /**
     * Obtiene planes por propietario y año
     */
    public List<SupplyPlan> getByOwnerIdAndYear(String ownerId, int year) {
        log.info("Buscando planes de abastecimiento para el propietario {} en el año {}", ownerId, year);
        List<SupplyPlan> ownerPlans = repository.findByOwnerId(ownerId);
        return ownerPlans.stream()
                .filter(plan -> plan.getYear() == year)
                .toList();
    }

    /**
     * Obtiene planes activos por propietario
     */
    public List<SupplyPlan> getActivePlansByOwnerId(String ownerId) {
        log.info("Buscando planes activos para el propietario: {}", ownerId);
        List<SupplyPlan> ownerPlans = repository.findByOwnerId(ownerId);
        return ownerPlans.stream()
                .filter(SupplyPlan::isActive)
                .toList();
    }
    
    /**
     * Obtiene todos los items de un plan específico
     */
    public List<SupplyPlanItem> getItemsByPlanId(String planId) {
        log.info("Buscando items del plan: {}", planId);
        return repository.findItemsByPlanId(planId);
    }
    
    /**
     * Obtiene solo los items activos de un plan específico
     */
    public List<SupplyPlanItem> getActiveItemsByPlanId(String planId) {
        log.info("Buscando items activos del plan: {}", planId);
        return repository.findActiveItemsByPlanId(planId);
    }

    /**
     * Verifica si el nombre de orden/plan está disponible como identificador en el año indicado.
     */
    public boolean existsByNameAndYear(String orderName, int year) {
        return repository.existsByNameAndYear(orderName, year);
    }
}