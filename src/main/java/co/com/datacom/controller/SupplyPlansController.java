package co.com.datacom.controller;

import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.adapters.SupplyPlansDataRepositoryAdapter;
import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.data.SupplyPlans;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/legacy/supply-plans")
public class SupplyPlansController {
  private static final Logger logger = LoggerFactory.getLogger(SupplyPlansController.class);
  private final SupplyPlansDataRepositoryAdapter adapter;

  public SupplyPlansController(SupplyPlansDataRepositoryAdapter adapter){
    this.adapter = adapter;
  }

  @PostMapping
  public ResponseEntity<Optional<SupplyPlans>> createSupplyPlans(@RequestBody SupplyPlans plans) throws Exception {
    try{
      logger.info("Creando un nuevo plan abastecimiento (legacy controller)");
      var response = adapter.createSupplyPlan(plans);
      if(response.isEmpty()) return new ResponseEntity<>(Optional.empty(), HttpStatus.CONFLICT);

      return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    catch (Exception e){
      throw new Error("Error: ", e);
    }
  }

  @GetMapping
  public ResponseEntity<Optional<List<SupplyPlans>>> getAllSupplyPlans() throws Exception{
    try{
        logger.info("Obtener todos los planes de abastecimiento");
        var listSupplyPlans =  adapter.getAllSupplyPlans();

        if(listSupplyPlans.isEmpty()){
           logger.warn("No se encuentran planes registrados.");
           return new ResponseEntity<>(Optional.empty(), HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(listSupplyPlans, HttpStatus.OK);
    }
    catch (Exception e){
      logger.error("Error {}: ", e.getMessage(), e);
      throw new Error("Error: ", e);
    }
  }
}
