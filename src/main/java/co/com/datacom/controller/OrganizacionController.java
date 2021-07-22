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

import co.com.datacom.entity.Organizaciones;
import co.com.datacom.service.IOrganizacionService;

@RestController
@RequestMapping(value = "/organizacion")
public class OrganizacionController {
	
	@Autowired
	private IOrganizacionService service;
	
	@GetMapping(value ="/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listar() throws Exception {
        return ResponseEntity.ok().body(this.service.listar());
    }

    @GetMapping(value ="/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listarPorId(@PathVariable("id") Long id) throws Exception {
        Optional<Organizaciones> oOrganizacion = this.service.listarPorId(id);
        if(oOrganizacion.isPresent()) {
            return ResponseEntity.ok().body(oOrganizacion.get());
        }
        return ResponseEntity.notFound().build();
    }
    
    @GetMapping(value ="/recientes", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> recientes() throws Exception {
        return ResponseEntity.ok().body(this.service.organizacionesRecientes());
    }
    
    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Long> registrar(@RequestBody Organizaciones organizacion) throws Exception {
        Long organizacionID = this.service.guardar(organizacion);
        return ResponseEntity.status(HttpStatus.CREATED).body(organizacionID);
    }
    
    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> modificar(@RequestBody Organizaciones organizacion, @PathVariable("id") Long id) throws Exception {

        Optional<Organizaciones> oOrganizacion = this.service.listarPorId(id);

        if(!oOrganizacion.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        
        Organizaciones organizacionDB = oOrganizacion.get();
        organizacionDB.setIdOrganizacion(organizacion.getIdOrganizacion());
        organizacionDB.setNombre(organizacion.getNombre());
        organizacionDB.setTipoActividad(organizacion.getTipoActividad());
        organizacionDB.setContacto(organizacion.getContacto());
        organizacionDB.setCorreo(organizacion.getCorreo());  
        organizacionDB.setTelefono(organizacion.getTelefono());
        organizacionDB.setDireccion(organizacion.getDireccion());  
        organizacionDB.setFechaActualizacion(organizacion.getFechaActualizacion());
        organizacionDB.setUsuarioActualizacion(organizacion.getUsuarioActualizacion());

        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(organizacionDB));

    }

}
