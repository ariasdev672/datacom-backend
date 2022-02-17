package co.com.datacom.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import co.com.datacom.entity.Integrante;
import co.com.datacom.service.IIntegranteService;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping(value = "integrante-hogar")
public class IntegranteController {
	
	@Autowired
	private IIntegranteService service;
	
	@GetMapping(value ="/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listar() throws Exception {
        return ResponseEntity.ok().body(this.service.listar());
    }

    @GetMapping(value ="/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listarPorId(@PathVariable("id") Long id) throws Exception {
        Optional<Integrante> oIntegrante = this.service.listarPorId(id);
        if(oIntegrante.isPresent()) {
            return ResponseEntity.ok().body(oIntegrante.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Long> registrar(@RequestBody Integrante integrante) throws Exception {
        log.info("Guardar Integrante de la vivienda: " + integrante.getFechaNacimiento() + integrante.getNoDocumento() + integrante.getNombre());
    	Long integranteID = this.service.guardar(integrante);
        return ResponseEntity.status(HttpStatus.CREATED).body(integranteID);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> modificar(@RequestBody Integrante integrante, @PathVariable("id") Long id) throws Exception {
    	log.info("Actualizar Integrante de la vivienda: " + integrante.getFechaNacimiento() + integrante.getNoDocumento() + integrante.getNombre());
        Optional<Integrante> oIntegrante = this.service.listarPorId(id);
        if(!oIntegrante.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        Integrante integranteDB = oIntegrante.get();
        integrante.setFechaCreacion(integranteDB.getFechaCreacion());
        integrante.setUsuarioCreacion(integranteDB.getUsuarioCreacion());

        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(integrante));

    }
    
    @DeleteMapping(value = "/{id}")
    public ResponseEntity<?> eliminar(@PathVariable("id") Long id) throws Exception {

        Optional<Integrante> integrante = service.listarPorId(id);

        if(!integrante.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        service.eliminarPorId(id);
        return ResponseEntity.status(HttpStatus.CREATED).body(true);
    }

}
