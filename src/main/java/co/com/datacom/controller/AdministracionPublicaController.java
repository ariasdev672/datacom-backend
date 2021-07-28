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

import co.com.datacom.entity.AdministracionPublica;
import co.com.datacom.service.IAdministracionPublicaService;

@RestController
@RequestMapping(value = "/administracion-publica")
public class AdministracionPublicaController {
	
	@Autowired
	private IAdministracionPublicaService administracionPublicaService;
	
	@GetMapping(value ="/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listar() throws Exception {
        return ResponseEntity.ok().body(this.administracionPublicaService.listar());
    }

    @GetMapping(value ="/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listarPorId(@PathVariable("id") Long id) throws Exception {
        Optional<AdministracionPublica> oParametro = this.administracionPublicaService.listarPorId(id);
        if(oParametro.isPresent()) {
            return ResponseEntity.ok().body(oParametro.get());
        }
        return ResponseEntity.notFound().build();
    }
    
    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Long> registrar(@RequestBody AdministracionPublica administracionPublica) throws Exception {
        Long parametroID = this.administracionPublicaService.guardar(administracionPublica);
        return ResponseEntity.status(HttpStatus.CREATED).body(parametroID);
    }
    
    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> modificar(@RequestBody AdministracionPublica administracionPublica, @PathVariable("id") Long id) throws Exception {

        Optional<AdministracionPublica> oAdministracionPublica = this.administracionPublicaService.listarPorId(id);

        if(!oAdministracionPublica.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        
        AdministracionPublica administracionPublicaDB = oAdministracionPublica.get();
        administracionPublicaDB.setCorreo(administracionPublica.getCorreo());
        administracionPublicaDB.setNombreContacto(administracionPublica.getNombreContacto());
        administracionPublicaDB.setTelefono(administracionPublica.getTelefono());
        administracionPublicaDB.setFechaActualizacion(administracionPublica.getFechaActualizacion());
        administracionPublicaDB.setUsuarioActualizacion(administracionPublica.getUsuarioActualizacion());
        administracionPublicaDB.setFuente(administracionPublica.getFuente());

        return ResponseEntity.status(HttpStatus.CREATED).body(administracionPublicaService.guardar(administracionPublicaDB));

    }
	
}
