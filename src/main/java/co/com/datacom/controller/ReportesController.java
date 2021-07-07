package co.com.datacom.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import co.com.datacom.service.IReporteService;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping(value = "/reportes")
public class ReportesController {
	
	@Autowired
	private IReporteService service;
	
	@GetMapping(value ="/ficha-municipal/{id}", produces = MediaType.APPLICATION_OCTET_STREAM_VALUE)
    public ResponseEntity<byte[]> fichaMunicipal(@PathVariable("id") Long id) throws Exception {
    	byte[] adjunto = null;
    	log.info("ID de consulta: " + id);
    	try {    		
			adjunto = service.fichaMunicipal(id);
		} catch (Exception e) {
			log.error("Error Controller ReportesController: " +  e.getMessage());
			return new ResponseEntity<>(adjunto, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return new ResponseEntity<>(adjunto, HttpStatus.OK);
    }
    
    @GetMapping(value ="/ficha-ico/{id}", produces = MediaType.APPLICATION_OCTET_STREAM_VALUE)
    public ResponseEntity<byte[]> fichaIco(@PathVariable("id") Long id) throws Exception {
    	byte[] adjunto = null;
    	log.info("ID de consulta: " + id);
    	try {    		
			adjunto = service.fichaIco(id);
		} catch (Exception e) {
			log.error("Error Controller ReportesController/FichaIco: " +  e.getMessage());
			return new ResponseEntity<>(adjunto, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return new ResponseEntity<>(adjunto, HttpStatus.OK);
    }
    
    @GetMapping(value ="/plan-trabajo/{id}", produces = MediaType.APPLICATION_OCTET_STREAM_VALUE)
    public ResponseEntity<byte[]> planTrabajo(@PathVariable("id") Long id) throws Exception {
    	byte[] adjunto = null;
    	log.info("ID de consulta: " + id);
    	try {    		
			adjunto = service.planTrabajoIco(id);
		} catch (Exception e) {
			log.error("Error Controller ReportesController/PlanTrabajo: " +  e.getMessage());
			return new ResponseEntity<>(adjunto, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return new ResponseEntity<>(adjunto, HttpStatus.OK);
    }

}
