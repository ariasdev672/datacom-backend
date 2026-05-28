package co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.adapters;

import co.com.datacom.domain.models.supplyorder.gateway.SupplyPlansRepository;
import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.SupplyPlansDataRepository;
import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.data.SupplyPlans;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class SupplyPlansDataRepositoryAdapter implements SupplyPlansRepository {
  private static final Logger logger = LoggerFactory.getLogger(SupplyPlansDataRepositoryAdapter.class);
  private final SupplyPlansDataRepository repository;
  private final SupplyPlansValidator validator;

  public SupplyPlansDataRepositoryAdapter(SupplyPlansDataRepository repository, SupplyPlansValidator validator) {
    this.repository = repository;
    this.validator = validator;
  }

  @Override
  public Optional<SupplyPlans> createSupplyPlan(SupplyPlans plans) throws Exception {
    try {
      if (!validator.validateSupplyPlans(plans)) {
        return Optional.empty();
      }
      // persist the plan to DB and return the saved entity
      if (plans.getId() == null) {
        plans.setId(UUID.randomUUID().toString());
      }
      var saved = repository.save(plans);
      return Optional.ofNullable(saved);
    } catch (Exception e) {
      logger.error("Error al intentar crear el plan de abastecimiento {}:", e.getMessage(), e);
      throw new Exception("Error al intentar crear el plan de abastecimiento", e);
    }
  }

  @Override
  public Optional<SupplyPlans> updateSupplyPlan(String id, SupplyPlans plans) {
    try {
      if (getSupplyPlanById(id).isEmpty())
        return Optional.empty();
      if (!validator.validateSupplyPlans(plans))
        return Optional.empty();
      return Optional.of(repository.save(plans));
    } catch (Exception e) {
      logger.error("Error {}:", e);
      throw new Error("Error: ", e);
    }
  }

  @Override
  public Optional<SupplyPlans> getSupplyPlanById(String id) {
    try {
      if (id == null) {
        logger.warn("No se permite datos nulos");
        return Optional.empty();
      }

      return repository.findById(id);
    } catch (Exception e) {
      throw new Error("Error: ", e);
    }
  }

  @Override
  public Optional<List<SupplyPlans>> getAllSupplyPlans() throws Exception {
    try {
      var listSupplyPlan = repository.findAll();
      if (listSupplyPlan.isEmpty()) {
        logger.warn("No se encontraron plan de abastecimiento registrados.");
        return Optional.empty();
      }

      return Optional.of(listSupplyPlan);
    } catch (Exception e) {
      throw new Exception("Error ", e);
    }
  }

  @Override
  public void deleteSupplyPlans(String id) throws Exception {
    try {
      if (id == null)
        return;

      repository.deleteById(id);
    } catch (Exception e) {
      throw new Exception("Error", e);
    }
  }
}
