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

import co.com.datacom.entity.ViasAcceso;
import co.com.datacom.service.IViasAccesoService;

@RestController
@RequestMapping(value = "/vias")
public class ViasAccesoController {
	
	@Autowired
	private IViasAccesoService service;
	
	@GetMapping(value ="/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listar() throws Exception {
        return ResponseEntity.ok().body(this.service.listar());
    }

    @GetMapping(value ="/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listarPorId(@PathVariable("id") Long id) throws Exception {
        Optional<ViasAcceso> oViasAcceso = this.service.listarPorId(id);
        if(oViasAcceso.isPresent()) {
            return ResponseEntity.ok().body(oViasAcceso.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Long> registrar(@RequestBody ViasAcceso viasAcceso) throws Exception {
        Long viasID = this.service.guardar(viasAcceso);
        return ResponseEntity.status(HttpStatus.CREATED).body(viasID);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> modificar(@RequestBody ViasAcceso viasAcceso, @PathVariable("id") Long id) throws Exception {

        Optional<ViasAcceso> optionalVias = this.service.listarPorId(id);
        if(!optionalVias.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        ViasAcceso viasDB = optionalVias.get();
        viasDB.setTipoVia(viasAcceso.getTipoVia());
        viasDB.setEstadoVia(viasAcceso.getEstadoVia());
        viasDB.setTransitable(viasAcceso.getTransitable()); 

        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(viasDB));

    }

}
