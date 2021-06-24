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

@RestController
@RequestMapping(value = "/reportes")
public class ReportesController {
	
	@Autowired
	private IReporteService service;
	
	@GetMapping(value ="/ficha-municipal/{id}", produces = MediaType.APPLICATION_OCTET_STREAM_VALUE)
    public ResponseEntity<byte[]> fichaMunicipal(@PathVariable("id") Long id) throws Exception {
    	byte[] adjunto = null;
    	try {
    		System.out.println("Documento: " + adjunto);
			adjunto = service.fichaMunicipal(id);
		} catch (Exception e) {
			System.err.println("Error: " +  e.getMessage());
			return new ResponseEntity<>(adjunto, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return new ResponseEntity<>(adjunto, HttpStatus.OK);
    }

}
