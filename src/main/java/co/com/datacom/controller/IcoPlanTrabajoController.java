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

import co.com.datacom.entity.IcoPlanTrabajo;
import co.com.datacom.service.IIcoPlanTrabajoService;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping(value = "ico-plan-trabajo")
public class IcoPlanTrabajoController {
	
	@Autowired
	private IIcoPlanTrabajoService service;
	
	@GetMapping(value ="/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listar() throws Exception {
        return ResponseEntity.ok().body(this.service.listar());
    }

    @GetMapping(value ="/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listarPorId(@PathVariable("id") Long id) throws Exception {
        Optional<IcoPlanTrabajo> oPlanTrabajo = this.service.listarPorId(id);
        if(oPlanTrabajo.isPresent()) {
            return ResponseEntity.ok().body(oPlanTrabajo.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Long> registrar(@RequestBody IcoPlanTrabajo planTrabajo) throws Exception {
    	log.info("Numero de Detalle: ", planTrabajo.getDetalle().size());
    	log.info("Titulo: ", planTrabajo.getTitulo());
        Long planTrabajoID = this.service.guardar(planTrabajo);
        return ResponseEntity.status(HttpStatus.CREATED).body(planTrabajoID);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> modificar(@RequestBody IcoPlanTrabajo planTrabajo, @PathVariable("id") Long id) throws Exception {

        Optional<IcoPlanTrabajo> oPlanTrabajo = this.service.listarPorId(id);
        if(!oPlanTrabajo.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        IcoPlanTrabajo planTrabajoDB = oPlanTrabajo.get();
        planTrabajoDB.setTitulo(planTrabajo.getTitulo());
        planTrabajoDB.setObservacion(planTrabajo.getObservacion());

        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(planTrabajoDB));

    }

}
