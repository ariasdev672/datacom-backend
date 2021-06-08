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

import co.com.datacom.entity.PersonaInfraestructuraSalud;
import co.com.datacom.service.IPersonalInfraestructuraSaludService;

@RestController
@RequestMapping(value = "personal-salud")
public class PersonalInfraestructuraSaludController {
	
	@Autowired
    private IPersonalInfraestructuraSaludService service;

    
    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> registrar(@RequestBody PersonaInfraestructuraSalud persona) throws Exception {
        Long personalID = service.guardar(persona);
        return ResponseEntity.ok(personalID);
    }
    
    @DeleteMapping(value = "/{id}")
    public ResponseEntity<?> eliminar(@PathVariable("id") Long id) throws Exception {

        Optional<PersonaInfraestructuraSalud> optionalPersonal = this.service.listarPorId(id);

        if(!optionalPersonal.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        this.service.eliminarPorId(id);
        return ResponseEntity.status(HttpStatus.CREATED).body(true);
    }

}
