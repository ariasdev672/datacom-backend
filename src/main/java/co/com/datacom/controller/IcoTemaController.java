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

import co.com.datacom.entity.IcoTema;
import co.com.datacom.service.IIcoTemaService;

@RestController
@RequestMapping(value = "ico-tema")
public class IcoTemaController {
	
	@Autowired
	private IIcoTemaService service;
	
	@GetMapping(value ="/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listar() throws Exception {
        return ResponseEntity.ok().body(this.service.listar());
    }

    @GetMapping(value ="/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listarPorId(@PathVariable("id") Long id) throws Exception {
        Optional<IcoTema> oTema = this.service.listarPorId(id);
        if(oTema.isPresent()) {
            return ResponseEntity.ok().body(oTema.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Long> registrar(@RequestBody IcoTema tema) throws Exception {
        Long temaID = this.service.guardar(tema);
        return ResponseEntity.status(HttpStatus.CREATED).body(temaID);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> modificar(@RequestBody IcoTema tema, @PathVariable("id") Long id) throws Exception {

        Optional<IcoTema> oTema = this.service.listarPorId(id);
        if(!oTema.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        IcoTema temaDB = oTema.get();
        temaDB.setDescripcion(tema.getDescripcion());
        temaDB.setPorcentaje(tema.getPorcentaje());

        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(temaDB));

    }

}
