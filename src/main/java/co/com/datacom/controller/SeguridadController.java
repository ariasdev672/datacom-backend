package co.com.datacom.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import co.com.datacom.entity.Seguridad;
import co.com.datacom.service.ISeguridadService;

@RestController
@RequestMapping(value = "/seguridad")
public class SeguridadController {
	
	@Autowired
	private ISeguridadService service;
	
	@GetMapping(value ="/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listar() throws Exception {
        return ResponseEntity.ok().body(this.service.listar());
    }

    @GetMapping(value ="/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listarPorId(@PathVariable("id") Long id) throws Exception {
        Optional<Seguridad> oSeguridad = this.service.listarPorId(id);
        if(oSeguridad.isPresent()) {
            return ResponseEntity.ok().body(oSeguridad.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Long> registrar(@RequestBody Seguridad seguridad) throws Exception {
        Long seguridadID = this.service.guardar(seguridad);
        return ResponseEntity.status(HttpStatus.CREATED).body(seguridadID);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> modificar(@RequestBody Seguridad seguridad, @PathVariable("id") Long id) throws Exception {

        Optional<Seguridad> optionalSeguridad = this.service.listarPorId(id);
        if(!optionalSeguridad.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        Seguridad seguridadDB = optionalSeguridad.get();
        seguridadDB.setEncuesta(seguridad.getEncuesta());
        seguridadDB.setAno(seguridad.getAno());
        seguridadDB.setHomicidiosPorAno(seguridad.getHomicidiosPorAno());
        seguridadDB.setTasaHomicidios(seguridad.getTasaHomicidios());
        seguridadDB.setPoblacionVictimaDelConflicto(seguridad.getPoblacionVictimaDelConflicto());
        seguridadDB.setOtrosDelitos(seguridad.getOtrosDelitos());        

        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(seguridadDB));

    }
	
	
}
