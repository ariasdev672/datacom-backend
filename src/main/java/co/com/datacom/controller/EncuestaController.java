package co.com.datacom.controller;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import co.com.datacom.converters.EncuestaConverter;
import co.com.datacom.dto.EncuestaDTO;
import co.com.datacom.entity.Encuesta;
import co.com.datacom.service.IEncuestaService;
import co.com.datacom.service.IIcoPlanTrabajoService;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping(value = "/encuesta")
public class EncuestaController {
	
	@Autowired
	private IEncuestaService service;
	
	@Autowired
	private IIcoPlanTrabajoService planTrabajoService;
	
	private EncuestaConverter converter = new EncuestaConverter();
	
	@GetMapping(value ="/", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> listar() throws Exception {
		return ResponseEntity.ok().body(this.service.listar());
	}
	
	@GetMapping(value ="/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> listarPorId(@PathVariable("id") Long id) throws Exception {		
		Optional<Encuesta> oEncuesta = this.service.listarPorId(id);
		if(oEncuesta.isPresent()) {
			return ResponseEntity.ok().body(oEncuesta.get());
		}
		return ResponseEntity.notFound().build();		
	}
	
	@GetMapping(value ="/total-encuestas-modulos", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> totalEncuestasPorModulos() throws Exception {
		return ResponseEntity.ok().body(this.service.totalEncuestasPorModulo());
	}
	
	@GetMapping(value ="/encuestas-por-departamentos", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> encuestasPorDepartamentos() throws Exception {
		return ResponseEntity.ok().body(this.service.totalEncuestasPorDepartamento());
	}
	
	@PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<Long> registrar(@RequestBody Encuesta encuesta) throws Exception {
		log.info("Registrar encuesta: " + encuesta.getTipoEncuesta().getTitle());
		Long encuestaID = this.service.guardar(encuesta);
		return ResponseEntity.status(HttpStatus.CREATED).body(encuestaID);
	}
	
	@PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> modificar(@RequestBody Encuesta encuesta, @PathVariable("id") Long id) throws Exception {
		log.info("Registrar encuesta: " + encuesta.getTipoEncuesta().getTitle());
        Optional<Encuesta> oEncuesta = this.service.listarPorId(id);

        if(!oEncuesta.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        
        Encuesta encuestaDB = oEncuesta.get();
        encuestaDB.setEncuestaCerrada(encuesta.getEncuestaCerrada());

        return ResponseEntity.status(HttpStatus.CREATED).body(service.actualizar(encuestaDB));

    }
	
	@GetMapping(value ="/en-proceso", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> enProceso(@RequestParam String filter, Pageable pageable) throws Exception {
		log.info("Filtro: " + filter);
		return ResponseEntity.ok().body(this.service.findEncuestasEnProceso(filter, pageable));

		
	}
	
	@GetMapping(value ="/cerradas", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> cerradas(@RequestParam String filter, Pageable pageable) throws Exception {
		return ResponseEntity.ok().body(this.service.findEncuestasCerradas(filter, pageable));
	}
	
	@GetMapping(value ="/{id}/tipo-encuesta", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> listarPorTipoEncuesta(@PathVariable("id") Long id) throws Exception {
		return ResponseEntity.ok().body(this.service.findByTipoEncuesta(id));
	}
	
	@GetMapping(value ="/comunidades", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> comunidades() throws Exception {
		return ResponseEntity.ok().body(this.service.listaComunidades());
	}
	
//	@GetMapping(value ="/{id}/plan-trabajo", produces = MediaType.APPLICATION_JSON_VALUE)
//	public ResponseEntity<?> listarPlanTrabajo(@PathVariable("id") Long id) throws Exception {
//		return ResponseEntity.ok().body(this.planTrabajoService.findByEncuestaID(id));
//	}

}
