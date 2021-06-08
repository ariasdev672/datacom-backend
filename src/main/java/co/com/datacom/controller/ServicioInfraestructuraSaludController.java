package co.com.datacom.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import co.com.datacom.entity.ServicioInfraestructuraSalud;
import co.com.datacom.service.IServicioInfraestructuraSaludService;

@RestController
@RequestMapping(value = "servicio-salud")
public class ServicioInfraestructuraSaludController {
	
	@Autowired
    private IServicioInfraestructuraSaludService service;

    
    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> registrar(@RequestBody ServicioInfraestructuraSalud servicio) throws Exception {
        Long servicioID = service.guardar(servicio);
        return ResponseEntity.ok(servicioID);
    }
    
    @DeleteMapping(value = "/{id}")
    public ResponseEntity<?> eliminar(@PathVariable("id") Long id) throws Exception {

        Optional<ServicioInfraestructuraSalud> optionalServicio = this.service.listarPorId(id);

        if(!optionalServicio.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        this.service.eliminarPorId(id);
        return ResponseEntity.status(HttpStatus.CREATED).body(true);
    }

}
