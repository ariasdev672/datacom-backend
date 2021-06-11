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

import co.com.datacom.entity.IcoSubarea;
import co.com.datacom.service.IIcoSubareaService;

@RestController
@RequestMapping(value = "ico-subarea")
public class IcoSubareaController {
	
	@Autowired
	private IIcoSubareaService service;
	
	@GetMapping(value ="/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listar() throws Exception {
        return ResponseEntity.ok().body(this.service.listar());
    }

    @GetMapping(value ="/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listarPorId(@PathVariable("id") Long id) throws Exception {
        Optional<IcoSubarea> oSubarea = this.service.listarPorId(id);
        if(oSubarea.isPresent()) {
            return ResponseEntity.ok().body(oSubarea.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Long> registrar(@RequestBody IcoSubarea subarea) throws Exception {
        Long subareaID = this.service.guardar(subarea);
        return ResponseEntity.status(HttpStatus.CREATED).body(subareaID);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> modificar(@RequestBody IcoSubarea subarea, @PathVariable("id") Long id) throws Exception {

        Optional<IcoSubarea> oSubrea = this.service.listarPorId(id);
        if(!oSubrea.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        IcoSubarea subareaDB = oSubrea.get();
        subareaDB.setDescripcion(subarea.getDescripcion());
        subareaDB.setPorcentaje(subarea.getPorcentaje());

        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(subareaDB));

    }

}
