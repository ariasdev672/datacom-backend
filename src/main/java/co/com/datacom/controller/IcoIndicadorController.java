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

import co.com.datacom.entity.IcoIndicador;
import co.com.datacom.service.IIcoIndicadorservice;

@RestController
@RequestMapping(value = "ico-indicador")
public class IcoIndicadorController {
	
	@Autowired
	private IIcoIndicadorservice service;
	
	@GetMapping(value ="/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listar() throws Exception {
        return ResponseEntity.ok().body(this.service.listar());
    }

    @GetMapping(value ="/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listarPorId(@PathVariable("id") Long id) throws Exception {
        Optional<IcoIndicador> oIndicador = this.service.listarPorId(id);
        if(oIndicador.isPresent()) {
            return ResponseEntity.ok().body(oIndicador.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Long> registrar(@RequestBody IcoIndicador tema) throws Exception {
        Long temaID = this.service.guardar(tema);
        return ResponseEntity.status(HttpStatus.CREATED).body(temaID);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> modificar(@RequestBody IcoIndicador indicador, @PathVariable("id") Long id) throws Exception {

        Optional<IcoIndicador> oIndicador = this.service.listarPorId(id);
        if(!oIndicador.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        IcoIndicador indicadorDB = oIndicador.get();
        indicadorDB.setDescripcion(indicador.getDescripcion());
        indicadorDB.setPorcentaje(indicador.getPorcentaje());

        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(indicadorDB));

    }

}
