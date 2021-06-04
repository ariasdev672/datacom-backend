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

import co.com.datacom.entity.Comunidad;
import co.com.datacom.service.IComunidadService;

@RestController
@RequestMapping(value = "/comunidad")
public class ComunidadController {
	
	@Autowired
    private IComunidadService service;

    @GetMapping(value ="/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listar() throws Exception {
        return ResponseEntity.ok().body(service.listar());
    }

    @GetMapping(value ="/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listarPorId(@PathVariable("id") Long id) throws Exception {
        Optional<Comunidad> oComunidad = service.listarPorId(id);
        if(oComunidad.isPresent()) {
            return ResponseEntity.ok().body(oComunidad.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Long> registrar(@RequestBody Comunidad comunidad) throws Exception {
        Long comunidadID = this.service.guardar(comunidad);
        return ResponseEntity.status(HttpStatus.CREATED).body(comunidadID);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> modificar(@RequestBody Comunidad comunidad, @PathVariable("id") Long id) throws Exception {

        Optional<Comunidad> oComunidad = service.listarPorId(id);

        if(!oComunidad.isPresent()) {
            return ResponseEntity.notFound().build();
        }

        Comunidad comunidadDB = oComunidad.get();
        comunidadDB.setMunicipio(comunidad.getMunicipio());
        comunidadDB.setCodigoDane(comunidad.getCodigoDane());
        comunidadDB.setNombreComunidad(comunidad.getNombreComunidad());
        comunidadDB.setTipoComunidad(comunidad.getTipoComunidad());

        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(comunidadDB));

    }

}
