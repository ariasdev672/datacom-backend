package co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.adapters;

import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.data.SupplyPlans;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;

import java.time.temporal.ChronoUnit;
import java.util.Set;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class SupplyPlansValidator {
  private static final Logger  logger = LoggerFactory.getLogger(SupplyPlansValidator.class);
  private final Validator validator;

  // Validator will be injected by Spring (LocalValidatorFactoryBean)
  public SupplyPlansValidator(Validator validator){
    this.validator = validator;
  }

  public boolean validateSupplyPlans(SupplyPlans plans){
    // Validate using jakarta validation annotations
    Set<ConstraintViolation<SupplyPlans>> violations = validator.validate(plans);

    if(!violations.isEmpty()){
      violations.forEach((violation) -> logger.warn("Validación fallida - {}: {}", violation.getPropertyPath(), violation.getMessage()));
      return false;
    }

    return validateBusinessRules(plans);
  }

  private boolean validateBusinessRules(SupplyPlans plans){
    if(plans.getEndDate().isBefore(plans.getStartDate())){
      logger.warn("Validación fallida: La fecha fin [{}] no puede ser anterior a la fecha inicio [{}]", plans.getEndDate(), plans.getStartDate());
      return false;
    }

    long daysBetween = ChronoUnit.DAYS.between(plans.getStartDate(), plans.getEndDate());
    if(daysBetween > 365){
      logger.warn("Validación fallida: El plan no puede exceder 365 días. Duración: {} días", daysBetween);
      return false;
    }

    logger.info("Validación exitosa para el plan: {}", plans.getName());
    return true;
  }
}
