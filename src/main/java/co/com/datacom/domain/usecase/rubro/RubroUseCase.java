package co.com.datacom.domain.usecase.rubro;

import co.com.datacom.domain.models.rubros.Rubro;
import co.com.datacom.repository.IRubroRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import co.com.datacom.repository.RubroJpaRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class RubroUseCase implements IRubroRepository {
  private static final Logger logger = LoggerFactory.getLogger(RubroUseCase.class);
  private final RubroJpaRepository repository;

  public RubroUseCase(RubroJpaRepository repository) {
    this.repository = repository;
  }

  @Override
  public Optional<Rubro> save(Rubro rubro) {
    try {
      if (rubro.getId() == null) {
        rubro.setId(UUID.randomUUID().toString());
      }
      if (rubro.getCreatedAt() == null) {
        rubro.setCreatedAt(LocalDate.now());
      }
      if (rubro.getCreatedBy() == null || rubro.getCreatedBy().isEmpty()) {
        rubro.setCreatedBy("SYSTEM");
      }
      if (rubro.getUsedBudget() == null) {
        rubro.setUsedBudget(BigDecimal.ZERO);
      }
      if (!validateRubro(rubro)) {
        return Optional.empty();
      }

      var savedRubro = repository.save(rubro);
      return Optional.of(savedRubro);
    } catch (Exception e) {
      throw new Error("Error al guardar el rubro: " + e.getMessage());
    }
  }

  @Override
  public Optional<Rubro> findById(String id) {
    try {
      if (id == null || id.isEmpty()) {
        logger.warn("No permite el ID nulo o vació");
        return Optional.empty();
      }

      var response = repository.findById(id);
      if (response.isEmpty()) {
        logger.warn("No se encuentra rubros registrado...");
        return Optional.empty();
      }

      return Optional.of(response.get());
    } catch (Exception e) {
      throw new Error("Error al obtener el rubro: " + e.getMessage());
    }
  }

  @Override
  public Optional<List<Rubro>> findAll() {
    var response = repository.findAll();
    if (response.isEmpty()) {
      logger.warn("No se encuentran rubros registrados..");
      return Optional.empty();
    }
    return Optional.of(response);
  }

  @Override
  public void deleteById(String id) {
    try {
      var existingRubro = findById(id);
      if (existingRubro.isEmpty()) {
        logger.warn("No existe rubros con el ID ingresado.");
        return;
      }

      repository.deleteById(id);
    } catch (Exception e) {
      throw new Error("Error al eliminar el rubro: " + e.getMessage());
    }
  }

  @Override
  public Optional<Boolean> existsById(String id) {
    return Optional.empty();
  }

  private boolean validateRubro(Rubro rubro) {
    if (rubro.getName() == null || rubro.getName().isEmpty()) {
      logger.warn("El nombre del rubro es requerido");
      return false;
    }

    if (rubro.getStartDate() == null) {
      logger.warn("La fecha de inicio es requerida");
      return false;
    }

    if (rubro.getEndDate() == null) {
      logger.warn("La fecha final es requerida");
      return false;
    }

    if (rubro.getTotalBudget() == null) {
      logger.warn("El presupuesto total es requerido");
      return false;
    }


    if (rubro.getEndDate().isBefore(rubro.getStartDate())) {
      logger.warn("La fecha final no se permite ser inferior a la fecha de inicio");
      return false;
    }

    if (rubro.getTotalBudget().compareTo(BigDecimal.ZERO) <= 0) {
      logger.warn("El valor presupuestado debe ser superior a cero. Valor actual: {}", rubro.getTotalBudget());
      return false;
    }
    return true;
  }

  @Override
  public Optional<List<Rubro>> findAllByPlanId(String planId) {
    try {
      var response = repository.findAllByPlanId(planId);
      if (response.isEmpty()) {
        logger.warn("No se encuentran rubros registrados para el plan ID: {}", planId);
        return Optional.empty();
      }
      return Optional.of(response.get());
    } catch (Exception e) {
      logger.warn("Error al obtener rubros por plan ID: {}", e.getMessage(), e);
      return Optional.empty();
    }
  }
}
