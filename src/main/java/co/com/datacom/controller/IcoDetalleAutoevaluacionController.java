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

import co.com.datacom.entity.IcoDetalleAutoevaluacion;
import co.com.datacom.service.IIcoDetalleAutoevaluacionService;

@RestController
@RequestMapping(value = "ico-detalle-autoevaluacion")
public class IcoDetalleAutoevaluacionController {
	
	@Autowired
	private IIcoDetalleAutoevaluacionService service;
	
	@GetMapping(value ="/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listar() throws Exception {
        return ResponseEntity.ok().body(this.service.listar());
    }

    @GetMapping(value ="/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listarPorId(@PathVariable("id") Long id) throws Exception {
        Optional<IcoDetalleAutoevaluacion> oDetalleAutoevaluacion = this.service.listarPorId(id);
        if(oDetalleAutoevaluacion.isPresent()) {
            return ResponseEntity.ok().body(oDetalleAutoevaluacion.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Long> registrar(@RequestBody IcoDetalleAutoevaluacion detalleAutoevaluacion) throws Exception {
        Long detalleAutoevaluacionID = this.service.guardar(detalleAutoevaluacion);
        return ResponseEntity.status(HttpStatus.CREATED).body(detalleAutoevaluacionID);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> modificar(@RequestBody IcoDetalleAutoevaluacion detalleAutoevaluacion, @PathVariable("id") Long id) throws Exception {

        Optional<IcoDetalleAutoevaluacion> oDetalleAutoevaluacion = this.service.listarPorId(id);
        if(!oDetalleAutoevaluacion.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        IcoDetalleAutoevaluacion detalleAutoevaluacionDB = oDetalleAutoevaluacion.get();
        
        detalleAutoevaluacionDB.setCalificacion(detalleAutoevaluacion.getCalificacion());
        detalleAutoevaluacionDB.setFechaActualizacion(detalleAutoevaluacion.getFechaActualizacion());
        detalleAutoevaluacionDB.setUsuarioActualizacion(detalleAutoevaluacion.getUsuarioActualizacion());

        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(detalleAutoevaluacionDB));

    }

}
