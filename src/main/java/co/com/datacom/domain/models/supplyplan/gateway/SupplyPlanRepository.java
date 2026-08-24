package co.com.datacom.domain.models.supplyplan.gateway;

import co.com.datacom.domain.models.supplyplan.SupplyPlan;
import co.com.datacom.domain.models.supplyplan.SupplyPlanItem;

import java.util.List;
import java.util.Optional;

/**
 * Gateway para operaciones de persistencia de SupplyPlan
 */
public interface SupplyPlanRepository {
    
    /**
     * Guarda un plan de abastecimiento
     */
    SupplyPlan save(SupplyPlan supplyPlan);
    
    /**
     * Busca un plan por ID
     */
    Optional<SupplyPlan> findById(String id);
    
    /**
     * Busca planes por propietario
     */
    List<SupplyPlan> findByOwnerId(String ownerId);
    
    /**
     * Busca planes por año
     */
    List<SupplyPlan> findByYear(int year);
    
    /**
     * Busca planes activos
     */
    List<SupplyPlan> findActivePlans();
    
    /**
     * Busca todos los planes (sin importar estado)
     */
    List<SupplyPlan> findAll();

    /**
     * Indica si ya existe un plan con el mismo nombre en el año fiscal indicado.
     */
    boolean existsByNameAndYear(String name, int year);
    
    /**
     * Elimina un plan
     */
    void deleteById(String id);
    
    /**
     * Guarda un item de plan
     */
    SupplyPlanItem saveItem(SupplyPlanItem item);
    
    /**
     * Busca un item por ID
     */
    Optional<SupplyPlanItem> findItemById(String itemId);
    
    /**
     * Busca items por plan ID
     */
    List<SupplyPlanItem> findItemsByPlanId(String planId);
    
    /**
     * Busca items activos por plan ID
     */
    List<SupplyPlanItem> findActiveItemsByPlanId(String planId);
    
    /**
     * Elimina un item
     */
    void deleteItemById(String itemId);
    
    /**
     * Actualiza el presupuesto usado de un item
     */
    SupplyPlanItem updateItemUsedBudget(String itemId, java.math.BigDecimal newUsedBudget);
} 