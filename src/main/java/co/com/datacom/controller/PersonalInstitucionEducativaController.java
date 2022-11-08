package co.com.datacom.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import co.com.datacom.entity.PersonalInstitucionEducativa;
import co.com.datacom.service.PersonalInstitucionEducativaService;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping(value = "personal-institucion")
public class PersonalInstitucionEducativaController {

    @Autowired
    private PersonalInstitucionEducativaService personalInstitucionEducativaService;

    @GetMapping(value = "/")
    public ResponseEntity<?> listar() throws Exception {
        return ResponseEntity.ok(personalInstitucionEducativaService.listar());
    }

    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> registrar(@RequestBody PersonalInstitucionEducativa personalInstitucionEducativa) throws Exception {
            	
    	Long personalInstitucionDB = personalInstitucionEducativaService.guardar(personalInstitucionEducativa);
        
        return ResponseEntity.ok(personalInstitucionDB);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> modificar(@RequestBody PersonalInstitucionEducativa personalInstitucionEducativa, @PathVariable("id") Long id) throws Exception {
        Optional<PersonalInstitucionEducativa> optionalPersonalInstitucionEducativa = personalInstitucionEducativaService.listarPorId(id);
         if(!optionalPersonalInstitucionEducativa.isPresent()){
             return ResponseEntity.notFound().build();
         }

         PersonalInstitucionEducativa personalInstitucionEducativaBD = optionalPersonalInstitucionEducativa.get();
         personalInstitucionEducativaBD.setIntitucionesEducativas(personalInstitucionEducativa.getIntitucionesEducativas());
         return ResponseEntity.ok(personalInstitucionEducativaService.guardar(personalInstitucionEducativaBD));

    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<?> listarPorId(@PathVariable("id") Long id) throws Exception {
        Optional<PersonalInstitucionEducativa> optionalPersonalInstitucionEducativa = personalInstitucionEducativaService.listarPorId(id);
         if (optionalPersonalInstitucionEducativa.isPresent()){
             return ResponseEntity.ok(optionalPersonalInstitucionEducativa.get());
         }
         return ResponseEntity.notFound().build();
    }
    
    @DeleteMapping(value = "/{id}")
    public ResponseEntity<?> eliminar(@PathVariable("id") Long id) throws Exception {

        Optional<PersonalInstitucionEducativa> optionalPersonal = this.personalInstitucionEducativaService.listarPorId(id);

        if(!optionalPersonal.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        this.personalInstitucionEducativaService.eliminarPorId(id);
        return ResponseEntity.status(HttpStatus.CREATED).body(true);
    }
    
}
