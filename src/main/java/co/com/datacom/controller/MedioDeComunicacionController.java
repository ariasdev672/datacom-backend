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

import co.com.datacom.entity.MediosDeComunicacion;
import co.com.datacom.service.IMedioDeComunicacionService;

@RestController
@RequestMapping(value = "/medios-comunicacion")
public class MedioDeComunicacionController {
	
	@Autowired
	private IMedioDeComunicacionService service;
	
	@GetMapping(value ="/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listar() throws Exception {
        return ResponseEntity.ok().body(this.service.listar());
    }

    @GetMapping(value ="/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listarPorId(@PathVariable("id") Long id) throws Exception {
        Optional<MediosDeComunicacion> oMedio = this.service.listarPorId(id);
        if(oMedio.isPresent()) {
            return ResponseEntity.ok().body(oMedio.get());
        }
        return ResponseEntity.notFound().build();
    }
    
    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Long> registrar(@RequestBody MediosDeComunicacion medio) throws Exception {
        Long medioID = this.service.guardar(medio);
        return ResponseEntity.status(HttpStatus.CREATED).body(medioID);
    }
    
    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> modificar(@RequestBody MediosDeComunicacion medio, @PathVariable("id") Long id) throws Exception {

        Optional<MediosDeComunicacion> oMedio = this.service.listarPorId(id);

        if(!oMedio.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        
        MediosDeComunicacion medioDB = oMedio.get();
        medioDB.setTipoMedio(medio.getTipoMedio());
        medioDB.setNombre(medio.getNombre());
        medioDB.setContacto(medio.getContacto());
        medioDB.setTelefono(medio.getTelefono());
        medioDB.setAlcance(medio.getAlcance());
        medioDB.setPublico(medio.getPublico());
        medioDB.setFechaActualizacion(medio.getFechaActualizacion());
        medioDB.setUsuarioActualizacion(medio.getUsuarioActualizacion());

        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(medioDB));

    }

}
