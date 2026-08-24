package co.com.datacom.infrastructure.drivenAdapter.jpa.supplyplan;

import co.com.datacom.domain.models.supplyplan.SupplyPlanStatus;
import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyplan.data.SupplyPlanData;
import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyplan.data.SupplyPlanItemData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SupplyPlanDataRepository extends JpaRepository<SupplyPlanData, String> {
    
    /**
     * Busca planes por propietario
     */
    List<SupplyPlanData> findByOwnerId(String ownerId);
    
    /**
     * Busca planes por año
     */
    List<SupplyPlanData> findByYear(int year);
    
    /**
     * Busca planes por estado
     */
    List<SupplyPlanData> findByStatus(SupplyPlanStatus status);
    
    /**
     * Busca planes por propietario y año
     */
    List<SupplyPlanData> findByOwnerIdAndYear(String ownerId, int year);

    /**
     * Verifica si ya existe un plan con el mismo nombre en el año (identificación única).
     */
    boolean existsByNameIgnoreCaseAndYear(String name, int year);
    
    /**
     * Busca planes activos por propietario
     */
    @Query("SELECT sp FROM SupplyPlanData sp WHERE sp.ownerId = :ownerId AND sp.status = 'ACTIVE'")
    List<SupplyPlanData> findActiveByOwnerId(@Param("ownerId") String ownerId);
    
    /**
     * Busca planes activos por año
     */
    @Query("SELECT sp FROM SupplyPlanData sp WHERE sp.year = :year AND sp.status = 'ACTIVE'")
    List<SupplyPlanData> findActiveByYear(@Param("year") int year);
}

 