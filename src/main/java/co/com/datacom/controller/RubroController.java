package co.com.datacom.controller;

import co.com.datacom.domain.models.rubros.Rubro;
import co.com.datacom.domain.usecase.rubro.RubroUseCase;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/api/v1/rubros")
public class RubroController {

  private static final Logger logger = LoggerFactory.getLogger(RubroController.class);
  private final RubroUseCase rubroUseCase;

  public RubroController(RubroUseCase rubroUseCase) {
    this.rubroUseCase = rubroUseCase;
  }

  @PostMapping
  public ResponseEntity<?> createRubro(@RequestBody Rubro rubro) throws Exception {
    try {
      var response = rubroUseCase.save(rubro);

      if (response.isEmpty()) {
        logger.warn("No se pudo guardar el rubro (validación fallida o error interno)");
        return new ResponseEntity<>("Error al validar o guardar el rubro", HttpStatus.BAD_REQUEST);
      }

      return new ResponseEntity<>("Se ha creado con éxito el rubro", HttpStatus.CREATED);
    } catch (Exception e) {
      logger.warn("Error {}:", e.getMessage(), e);
      return new ResponseEntity<>("Error al intentar crear un Rubro, Error: " + e.getMessage() + e,
          HttpStatus.CONFLICT);
    }
  }

  @GetMapping
  public ResponseEntity<?> getAllRubros() throws Exception {
    try {
      var response = rubroUseCase.findAll();
      return new ResponseEntity<>(response.orElse(null), HttpStatus.OK);
    } catch (Exception e) {
      logger.warn("Error al obtener todos los rubros: {}", e.getMessage(), e);
      return new ResponseEntity<>("Error al intentar obtener todos los rubros, Error: " + e.getMessage() + e,
          HttpStatus.CONFLICT);
    }
  }

  @GetMapping("/plan/{planId}")
  public ResponseEntity<?> getAllRubrosByPlanId(@PathVariable String planId) throws Exception {
    try {
      var response = rubroUseCase.findAllByPlanId(planId);
      return new ResponseEntity<>(response.orElse(null), HttpStatus.OK);
    } catch (Exception e) {
      logger.warn("Error al obtener todos los rubros: {}", e.getMessage(), e);
      return new ResponseEntity<>("Error al intentar obtener todos los rubros, Error: " + e.getMessage() + e,
          HttpStatus.CONFLICT);
    }
  }

  @GetMapping("/{id}")
  public ResponseEntity<?> getRubroById(@PathVariable String id) throws Exception {
    try {
      var response = rubroUseCase.findById(id);
      return new ResponseEntity<>(response.orElse(null), HttpStatus.OK);
    } catch (Exception e) {
      logger.warn("Error al obtener el rubro: {}", e.getMessage(), e);
      return new ResponseEntity<>("Error al intentar obtener el rubro, Error: " + e.getMessage() + e,
          HttpStatus.CONFLICT);
    }
  }
}
