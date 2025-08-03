package co.com.datacom.infrastructure.drivenAdapter.jpa.supplyplan;

import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyplan.data.SupplyPlanItemData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SupplyPlanItemDataRepository extends JpaRepository<SupplyPlanItemData, String> {
    
    /**
     * Busca items por plan
     */
    List<SupplyPlanItemData> findByPlanId(String planId);
    
    /**
     * Busca items activos por plan
     */
    List<SupplyPlanItemData> findByPlanIdAndActiveTrue(String planId);
    
    /**
     * Busca un item específico
     */
    Optional<SupplyPlanItemData> findById(String id);
} 