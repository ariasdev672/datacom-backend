package co.com.datacom.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import co.com.datacom.service.IFichaMunicipioService;

@RestController
@RequestMapping(value = "/ficha-municipio")
public class FichaMunicipioController {
	
	@Autowired
    private IFichaMunicipioService fichaMunicipioService;
	
	@GetMapping(value ="/{id}/info-general", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> informacionGeneral(@PathVariable("id") Long id) throws Exception {        
		return ResponseEntity.ok().body(this.fichaMunicipioService.informacionGeneral(id));
    }
	
	@GetMapping(value ="/{id}/poblacion", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> poblacion(@PathVariable("id") Long id) throws Exception {
		return ResponseEntity.ok().body(this.fichaMunicipioService.poblacion(id));
    }
	
	@GetMapping(value ="/{id}/calidad-de-vida", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> calidad_vida(@PathVariable("id") Long id) throws Exception {
		return ResponseEntity.ok().body(this.fichaMunicipioService.calidadDeVida(id));
    }

}
