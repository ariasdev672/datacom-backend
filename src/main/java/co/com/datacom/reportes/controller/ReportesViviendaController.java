package co.com.datacom.reportes.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import co.com.datacom.reportes.dto.RVEncuestadorDTO;
import co.com.datacom.reportes.service.IReportesViviendaService;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping(value = "/reportes-vivienda")
public class ReportesViviendaController {
	
	@Autowired
    private IReportesViviendaService service;


    @GetMapping(value = "/{encuestador}/por-encuestador")
    public ResponseEntity<?> listar(@PathVariable("encuestador") RVEncuestadorDTO encuestador) throws Exception {
    	log.info("Encuestador: " + encuestador);
    	    	   	
        return null; //ResponseEntity.ok().body(service.viviendaPorEncuestador(encuestador));
        
    }
    
    @PostMapping(value = "/por-encuestador")
    public ResponseEntity<?> reporteViviendaPorEncuestador(@RequestBody RVEncuestadorDTO encuestador) throws Exception {
    	log.info("Encuestador: " + encuestador);
    	    	   	
        return ResponseEntity.ok().body(service.viviendaPorEncuestador(encuestador));
        
    }
    
    @GetMapping(value = "/{id}/por-comunidad")
    public ResponseEntity<?> porComunidad(@PathVariable("id") Long id) throws Exception {
    	log.info("Comunidad ID: " + id);
    	    	   	
        return ResponseEntity.ok().body(service.viviendaPorComunidad(id));
        
    }

}
