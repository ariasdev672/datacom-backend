package co.com.datacom.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import co.com.datacom.entity.IcoEvaluacion;
import co.com.datacom.service.IIcoEvaluacionService;

@RestController
@RequestMapping(value = "/ico-evaluacion")
public class IcoEvaluacionController {
	
	@Autowired
	private IIcoEvaluacionService service;
	
	@GetMapping(value = "/")
    public ResponseEntity<?> listar() throws Exception {
        return ResponseEntity.ok().body(service.listar());
    }
	
	@PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> registrar(@RequestBody IcoEvaluacion evaluacion) throws Exception {
       Long icoEvaluacionID = service.guardar(evaluacion);
       return ResponseEntity.ok(icoEvaluacionID);
    }

}
