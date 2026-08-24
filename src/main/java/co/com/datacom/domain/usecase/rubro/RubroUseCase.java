package co.com.datacom.domain.usecase.rubro;

import co.com.datacom.domain.models.rubros.Rubro;
import co.com.datacom.repository.IRubroRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import co.com.datacom.repository.RubroJpaRepository;
import co.com.datacom.service.rubro.RubroService;
import co.com.datacom.util.ErrorCode;
import co.com.datacom.util.RubroBusinessException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class RubroUseCase implements IRubroRepository {
  private static final Logger logger = LoggerFactory.getLogger(RubroUseCase.class);
  private final RubroService rubroService;
  private final RubroJpaRepository repository;

  public RubroUseCase(RubroService rubroService, RubroJpaRepository repository) {
    this.rubroService = rubroService;
    this.repository = repository;
  }

  @Override
  public Optional<Rubro> save(Rubro rubro) {
    String rubroId = rubro != null ? rubro.getId() : null;
    logger.info("RubroUseCase.save inicio id={} planId={} name={}",
        rubroId, rubro != null ? rubro.getPlanId() : null, rubro != null ? rubro.getName() : null);
    validateRubro(rubro);
    boolean updateRequested = rubroId != null && !rubroId.isBlank();
    logger.info("RubroUseCase.save validación OK id={} modo={}", rubroId, updateRequested ? "UPDATE" : "CREATE");
    Optional<Rubro> saved = rubroService.save(rubro);
    logger.info("RubroUseCase.save fin id={} persisted={}", rubroId, saved.isPresent());
    return saved;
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

  private void validateRubro(Rubro rubro) {
    if (rubro.getName() == null || rubro.getName().isEmpty()) {
      throw new RubroBusinessException("El nombre del rubro es requerido", ErrorCode.INVALID_DATA, null);
    }

    if (rubro.getStartDate() == null) {
      throw new RubroBusinessException("La fecha de inicio es requerida", ErrorCode.INVALID_DATA, null);
    }

    if (rubro.getEndDate() == null) {
      throw new RubroBusinessException("La fecha final es requerida", ErrorCode.INVALID_DATA, null);
    }

    if (rubro.getTotalBudget() == null) {
      throw new RubroBusinessException("El presupuesto total es requerido", ErrorCode.INVALID_DATA, null);
    }

    if (rubro.getEndDate().isBefore(rubro.getStartDate())) {
      throw new RubroBusinessException(
          "La fecha final no puede ser anterior a la fecha de inicio", ErrorCode.INVALID_DATA, null);
    }

    if (rubro.getTotalBudget().compareTo(BigDecimal.ZERO) <= 0) {
      throw new RubroBusinessException(
          "El valor presupuestado debe ser superior a cero. Valor actual: " + rubro.getTotalBudget(),
          ErrorCode.INVALID_DATA, null);
    }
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

  @Override
  public Optional<Rubro> update(Rubro rubro) {
    try {
      var existingRubro = findById(rubro.getId());
      if (existingRubro.isEmpty()) {
        logger.warn("No existe rubros con el ID ingresado.");
        return Optional.empty();
      }

      // Preservar usedBudget del registro existente para evitar null
      rubro.setUsedBudget(existingRubro.get().getUsedBudget());
      rubro.setCreatedAt(existingRubro.get().getCreatedAt());
      rubro.setCreatedBy(existingRubro.get().getCreatedBy());

      return Optional.of(repository.save(rubro));
    }
    catch (Exception e) {
      logger.error("Error inesperado al actualizar rubro {}: {}", rubro.getId(), e.getMessage());
      throw new Error("Error al actualizar el rubro: " + e.getMessage());
    }
  }
}
