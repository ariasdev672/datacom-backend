package co.com.datacom.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import co.com.datacom.converters.IcoConverter;
import co.com.datacom.entity.IcoEvaluacion;
import co.com.datacom.entity.IcoIndicador;
import co.com.datacom.service.IIcoEvaluacionService;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping(value = "/ico-evaluacion")
public class IcoEvaluacionController {
	
	@Autowired
	private IIcoEvaluacionService service;
	
	private IcoConverter converter = new IcoConverter();
	
	@GetMapping(value = "/")
    public ResponseEntity<?> listar() throws Exception {
//        return ResponseEntity.ok().body(service.listar());
		return ResponseEntity.ok().body(converter.fromEntity(service.listar()));
    }
	
	@GetMapping(value ="/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listarPorId(@PathVariable("id") Long id) throws Exception {
        Optional<IcoEvaluacion> oEvaluacion = service.listarPorId(id);
        if(oEvaluacion.isPresent()) {
            return ResponseEntity.ok().body(oEvaluacion.get());
        }
        return ResponseEntity.notFound().build();
    }
	
	@GetMapping(value ="/jac/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listarPorJacId(@PathVariable("id") Long id) throws Exception {
        List<IcoEvaluacion> oEvaluacion = service.listarPorJacId(id);
        
        return ResponseEntity.ok().body(oEvaluacion);
        
    }
	
	@PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> registrar(@RequestBody IcoEvaluacion evaluacion) throws Exception {
		log.info("Prueba: ", evaluacion.getDescripcion());
       Long icoEvaluacionID = service.guardar(evaluacion);
       return ResponseEntity.ok(icoEvaluacionID);
    }

}
