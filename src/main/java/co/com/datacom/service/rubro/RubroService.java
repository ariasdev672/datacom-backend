package co.com.datacom.service.rubro;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import co.com.datacom.domain.models.rubros.Rubro;
import co.com.datacom.repository.RubroJpaRepository;
import co.com.datacom.util.ErrorCode;
import co.com.datacom.util.RubroBusinessException;
import co.com.datacom.util.RubroDatabaseException;

@Service
@Transactional
public class RubroService {

  private static final Logger log = LoggerFactory.getLogger(RubroService.class);
  private static final String SYSTEM_USER = "SYSTEM";

  private final RubroJpaRepository repository;

  public RubroService(RubroJpaRepository repository) {
    this.repository = repository;
  }

  public Optional<Rubro> save(Rubro rubro) {
    if (rubro == null) {
      throw new RubroBusinessException("El objeto Rubro no puede ser nulo", ErrorCode.NULL_RUBRO, null);
    }

    boolean isNew = rubro.getId() == null || rubro.getId().trim().isEmpty();
    log.info("RubroService.save inicio id={} modo={} planId={} name={}",
        rubro.getId(), isNew ? "CREATE" : "UPDATE", rubro.getPlanId(), rubro.getName());

    var existingRubroOpt = isNew ? Optional.empty() : repository.findById(rubro.getId());

    try {
      if (existingRubroOpt.isEmpty()) {
        log.info("RubroService.save rubro no existente, se inicializa como nuevo id={}", rubro.getId());
        rubro = initializeNewRubro(rubro);
      } else {
        log.info("RubroService.save rubro existente encontrado id={}, se preservan campos de auditoría",
            rubro.getId());
        rubro = preserveAndUpdateExistingRubro(rubro);
      }

      Rubro saved = repository.save(rubro);
      log.info("{} de rubro exitosa con ID: {}", isNew ? "Creación" : "Actualización", saved.getId());
      return Optional.of(saved);

    } catch (DataIntegrityViolationException e) {
      log.error("Violación de integridad al guardar rubro {}", rubro.getId(), e);
      throw new RubroDatabaseException("Error de base de datos", ErrorCode.DUPLICATE_KEY, e);
    } catch (RubroBusinessException e) {
      throw e;
    } catch (Exception e) {
      log.error("Error inesperado al guardar rubro {}", rubro.getId(), e);
      throw new RubroBusinessException("Error interno del sistema", ErrorCode.UNKNOWN_ERROR, e);
    }
  }

  private Rubro initializeNewRubro(Rubro rubro) {
    rubro.setId(UUID.randomUUID().toString());
    rubro.setCreatedAt(LocalDate.now());
    rubro.setCreatedBy(getCurrentUserIdOrSystem());
    if (rubro.getUsedBudget() == null) {
      rubro.setUsedBudget(BigDecimal.ZERO);
    }
    if (rubro.getStartDate() == null) {
      rubro.setStartDate(LocalDate.now());
    }
    if (rubro.getEndDate() == null) {
      rubro.setEndDate(LocalDate.now());
    }
    return rubro;
  }

  private Rubro preserveAndUpdateExistingRubro(Rubro rubroUpdate) {
    var existingOpt = repository.findById(rubroUpdate.getId());
    if (existingOpt.isEmpty()) {
      throw new RubroBusinessException(
          "El rubro con ID " + rubroUpdate.getId() + " no existe.", ErrorCode.NOT_FOUND, null);
    }

    Rubro existing = existingOpt.get();
    log.info("RubroService.preserveAndUpdateExistingRubro id={} currentName={} newName={} currentTotal={} newTotal={}",
        existing.getId(), existing.getName(), rubroUpdate.getName(), existing.getTotalBudget(), rubroUpdate.getTotalBudget());

    rubroUpdate.setCreatedAt(existing.getCreatedAt());
    rubroUpdate.setCreatedBy(existing.getCreatedBy());
    rubroUpdate.setUsedBudget(existing.getUsedBudget());

    log.info("RubroService.preserveAndUpdateExistingRubro id={} createdAt/createdBy/usedBudget preservados",
        existing.getId());
    return repository.save(rubroUpdate);
  }

  private String getCurrentUserIdOrSystem() {
    var auth = SecurityContextHolder.getContext().getAuthentication();
    if (auth != null && auth.getName() != null && !auth.getName().isEmpty()) {
      return auth.getName();
    }
    return SYSTEM_USER;
  }
}
