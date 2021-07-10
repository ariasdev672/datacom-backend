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

import co.com.datacom.entity.IcoPlanTrabajoDetalle;
import co.com.datacom.service.IIcoPlanTrabajoDetalleService;

@RestController
@RequestMapping(value = "ico-plan-trabajo-detalle")
public class IcoPlanTrabajoDetalleController {
	
	@Autowired
	private IIcoPlanTrabajoDetalleService service;
	
	@GetMapping(value ="/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listar() throws Exception {
        return ResponseEntity.ok().body(this.service.listar());
    }

    @GetMapping(value ="/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listarPorId(@PathVariable("id") Long id) throws Exception {
        Optional<IcoPlanTrabajoDetalle> oPlanTrabajoDetalle = this.service.listarPorId(id);
        if(oPlanTrabajoDetalle.isPresent()) {
            return ResponseEntity.ok().body(oPlanTrabajoDetalle.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Long> registrar(@RequestBody IcoPlanTrabajoDetalle planTrabajoDetalle) throws Exception {
        Long planTrabajoDetalleID = this.service.guardar(planTrabajoDetalle);
        return ResponseEntity.status(HttpStatus.CREATED).body(planTrabajoDetalleID);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> modificar(@RequestBody IcoPlanTrabajoDetalle planTrabajoDetalle, @PathVariable("id") Long id) throws Exception {

        Optional<IcoPlanTrabajoDetalle> oPlanTrabajoDetalle = this.service.listarPorId(id);
        if(!oPlanTrabajoDetalle.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        IcoPlanTrabajoDetalle planTrabajoDetalleDB = oPlanTrabajoDetalle.get();
        planTrabajoDetalleDB.setActividad(planTrabajoDetalle.getActividad());
        planTrabajoDetalleDB.setResponsable(planTrabajoDetalle.getResponsable());
        planTrabajoDetalleDB.setCargo(planTrabajoDetalle.getCargo());
        planTrabajoDetalleDB.setFecha_vencimiento(planTrabajoDetalle.getFecha_vencimiento());
        planTrabajoDetalleDB.setFechaActualizacion(planTrabajoDetalle.getFechaActualizacion());
        planTrabajoDetalleDB.setUsuarioActualizacion(planTrabajoDetalle.getUsuarioActualizacion());

        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(planTrabajoDetalleDB));

    }

}
