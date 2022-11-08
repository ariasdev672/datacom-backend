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

import co.com.datacom.entity.Ecosistema;
import co.com.datacom.service.IEcosistemaService;

@RestController
@RequestMapping(value = "ecosistemas")
public class EcosistemaController {
	
	@Autowired
	private IEcosistemaService service;
	
	@GetMapping(value ="/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listar() throws Exception {
        return ResponseEntity.ok().body(this.service.listar());
    }

    @GetMapping(value ="/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listarPorId(@PathVariable("id") Long id) throws Exception {
        Optional<Ecosistema> oEcosistema = this.service.listarPorId(id);
        if(oEcosistema.isPresent()) {
            return ResponseEntity.ok().body(oEcosistema.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Long> registrar(@RequestBody Ecosistema ecosistema) throws Exception {
        Long ecosistemaID = this.service.guardar(ecosistema);
        return ResponseEntity.status(HttpStatus.CREATED).body(ecosistemaID);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> modificar(@RequestBody Ecosistema ecosistema, @PathVariable("id") Long id) throws Exception {

        Optional<Ecosistema> optionalEcosistema = this.service.listarPorId(id);
        if(!optionalEcosistema.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        Ecosistema ecosistemaDB = optionalEcosistema.get();
        ecosistemaDB.setNombre(ecosistema.getNombre());
        ecosistemaDB.setTipoEcosistema(ecosistema.getTipoEcosistema());
        ecosistemaDB.setUsuarioActualizacion(ecosistema.getUsuarioActualizacion());

        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(ecosistemaDB));

    }

}
