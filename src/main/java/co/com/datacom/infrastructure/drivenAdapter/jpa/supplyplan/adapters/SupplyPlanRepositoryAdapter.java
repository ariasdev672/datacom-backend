package co.com.datacom.infrastructure.drivenAdapter.jpa.supplyplan.adapters;

import co.com.datacom.domain.models.supplyplan.SupplyPlan;
import co.com.datacom.domain.models.supplyplan.SupplyPlanItem;
import co.com.datacom.domain.models.supplyplan.SupplyPlanStatus;
import co.com.datacom.domain.models.supplyplan.gateway.SupplyPlanRepository;
import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyplan.SupplyPlanDataRepository;
import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyplan.SupplyPlanItemDataRepository;
import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyplan.mappers.SupplyPlanDataMapper;
import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyplan.mappers.SupplyPlanItemDataMapper;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.transaction.annotation.Transactional;

@Repository
@RequiredArgsConstructor
public class SupplyPlanRepositoryAdapter implements SupplyPlanRepository {
    
    private static final Logger log = LoggerFactory.getLogger(SupplyPlanRepositoryAdapter.class);
    
    private final SupplyPlanDataRepository supplyPlanDataRepository;
    private final SupplyPlanItemDataRepository supplyPlanItemDataRepository;

    @Override
    public SupplyPlan save(SupplyPlan supplyPlan) {
        log.info("Guardando plan de abastecimiento: {}", supplyPlan.getId());
        
        var data = SupplyPlanDataMapper.toData(supplyPlan);
        var savedData = supplyPlanDataRepository.save(data);
        
        return SupplyPlanDataMapper.toEntity(savedData);
    }

    @Override
    public Optional<SupplyPlan> findById(String id) {
        log.debug("Buscando plan de abastecimiento por ID: {}", id);
        
        return supplyPlanDataRepository.findById(id)
                .map(SupplyPlanDataMapper::toEntity);
    }

    @Override
    public List<SupplyPlan> findByOwnerId(String ownerId) {
        log.debug("Buscando planes de abastecimiento por propietario: {}", ownerId);
        
        return supplyPlanDataRepository.findByOwnerId(ownerId)
                .stream()
                .map(SupplyPlanDataMapper::toEntity)
                .collect(Collectors.toList());
    }

    @Override
    public List<SupplyPlan> findByYear(int year) {
        log.debug("Buscando planes de abastecimiento por año: {}", year);
        
        return supplyPlanDataRepository.findByYear(year)
                .stream()
                .map(SupplyPlanDataMapper::toEntity)
                .collect(Collectors.toList());
    }



    @Override
    public void deleteById(String id) {
        log.info("Eliminando plan de abastecimiento: {}", id);
        supplyPlanDataRepository.deleteById(id);
    }

    @Override
    public List<SupplyPlan> findActivePlans() {
        log.debug("Buscando todos los planes activos");
        
        return supplyPlanDataRepository.findByStatus(SupplyPlanStatus.ACTIVE)
                .stream()
                .map(SupplyPlanDataMapper::toEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<SupplyPlan> findAll() {
        log.debug("Buscando todos los planes de abastecimiento (todos los estados)");
        
        return supplyPlanDataRepository.findAll()
                .stream()
                .map(SupplyPlanDataMapper::toEntity)
                .collect(Collectors.toList());
    }

    @Override
    public boolean existsByNameAndYear(String name, int year) {
        if (name == null || name.trim().isEmpty()) {
            return false;
        }
        return supplyPlanDataRepository.existsByNameIgnoreCaseAndYear(name.trim(), year);
    }

    @Override
    public Optional<SupplyPlanItem> findItemById(String itemId) {
        log.debug("Buscando item de plan por ID: {}", itemId);
        
        return supplyPlanItemDataRepository.findById(itemId)
                .map(SupplyPlanItemDataMapper::toEntity);
    }

    @Override
    public List<SupplyPlanItem> findItemsByPlanId(String planId) {
        log.debug("Buscando items del plan: {}", planId);
        
        return supplyPlanItemDataRepository.findByPlanId(planId)
                .stream()
                .map(SupplyPlanItemDataMapper::toEntity)
                .collect(Collectors.toList());
    }

    @Override
    public SupplyPlanItem saveItem(SupplyPlanItem item) {
        log.info("Guardando item de plan: {}", item.getId());
        
        var data = SupplyPlanItemDataMapper.toData(item);
        var savedData = supplyPlanItemDataRepository.save(data);
        
        return SupplyPlanItemDataMapper.toEntity(savedData);
    }

    @Override
    public void deleteItemById(String itemId) {
        log.info("Eliminando item de plan: {}", itemId);
        supplyPlanItemDataRepository.deleteById(itemId);
    }

    @Override
    public List<SupplyPlanItem> findActiveItemsByPlanId(String planId) {
        log.debug("Buscando items activos del plan: {}", planId);
        
        return supplyPlanItemDataRepository.findByPlanIdAndActiveTrue(planId)
                .stream()
                .map(SupplyPlanItemDataMapper::toEntity)
                .collect(Collectors.toList());
    }

    @Override
    public SupplyPlanItem updateItemUsedBudget(String itemId, java.math.BigDecimal newUsedBudget) {
        log.info("Actualizando presupuesto usado del item: {} a {} (sumando al presupuesto actual)", itemId, newUsedBudget);
        return supplyPlanItemDataRepository.findById(itemId)
                .map(data -> {
                    java.math.BigDecimal currentUsedBudget = data.getUsedBudget() != null ? data.getUsedBudget() : java.math.BigDecimal.ZERO;
                    java.math.BigDecimal updatedBudget = currentUsedBudget.add(newUsedBudget);
                    data.setUsedBudget(updatedBudget);
                    var savedData = supplyPlanItemDataRepository.save(data);
                    return SupplyPlanItemDataMapper.toEntity(savedData);
                })
                .orElseThrow(() -> new RuntimeException("Item no encontrado: " + itemId));
    }
}

