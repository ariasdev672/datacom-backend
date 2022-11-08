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

import co.com.datacom.entity.InfraestructuraPublica;
import co.com.datacom.service.IInfraestructuraPublicaService;

@RestController
@RequestMapping(value = "/infraestructura-publica")
public class InfraestructuraPublicaController {
	
	@Autowired
	private IInfraestructuraPublicaService service;
	
	@GetMapping(value ="/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listar() throws Exception {
        return ResponseEntity.ok().body(this.service.listar());
    }

    @GetMapping(value ="/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listarPorId(@PathVariable("id") Long id) throws Exception {
        Optional<InfraestructuraPublica> oInfraestructura = this.service.listarPorId(id);
        if(oInfraestructura.isPresent()) {
            return ResponseEntity.ok().body(oInfraestructura.get());
        }
        return ResponseEntity.notFound().build();
    }
    
    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Long> registrar(@RequestBody InfraestructuraPublica infraestructura) throws Exception {
        Long infraestructuraID = this.service.guardar(infraestructura);
        return ResponseEntity.status(HttpStatus.CREATED).body(infraestructuraID);
    }
    
    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> modificar(@RequestBody InfraestructuraPublica infraestructura, @PathVariable("id") Long id) throws Exception {

        Optional<InfraestructuraPublica> oInfraestructura = this.service.listarPorId(id);

        if(!oInfraestructura.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        
        InfraestructuraPublica infraestructuraDB = oInfraestructura.get();
        infraestructuraDB.setTipoInfraestructura(infraestructura.getTipoInfraestructura());
        infraestructuraDB.setContacto(infraestructura.getContacto());
        infraestructuraDB.setCorreo(infraestructura.getCorreo());  
        infraestructuraDB.setTelefono(infraestructura.getTelefono());
        infraestructuraDB.setDireccion(infraestructura.getDireccion());
        infraestructuraDB.setFechaActualizacion(infraestructura.getFechaActualizacion());
        infraestructuraDB.setUsuarioActualizacion(infraestructura.getUsuarioActualizacion());  

        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(infraestructuraDB));

    }

}
