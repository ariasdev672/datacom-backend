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
import co.com.datacom.entity.PoliticasPublicas;
import co.com.datacom.service.IPoliticasPublicasService;

@RestController
@RequestMapping(value = "/politicas-publicas")
public class PoliticasPublicasController {
	
	@Autowired
	private IPoliticasPublicasService service;
	
	@GetMapping(value ="/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listar() throws Exception {
        return ResponseEntity.ok().body(this.service.listar());
    }

    @GetMapping(value ="/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listarPorId(@PathVariable("id") Long id) throws Exception {
        Optional<PoliticasPublicas> oPolitica = this.service.listarPorId(id);
        if(oPolitica.isPresent()) {
            return ResponseEntity.ok().body(oPolitica.get());
        }
        return ResponseEntity.notFound().build();
    }
    
    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Long> registrar(@RequestBody PoliticasPublicas politica) throws Exception {
        Long politicaID = this.service.guardar(politica);
        return ResponseEntity.status(HttpStatus.CREATED).body(politicaID);
    }
    
    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> modificar(@RequestBody PoliticasPublicas politica, @PathVariable("id") Long id) throws Exception {

        Optional<PoliticasPublicas> oPolitica = this.service.listarPorId(id);

        if(!oPolitica.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        
        PoliticasPublicas politicaDB = oPolitica.get();
        politicaDB.setNumero(politica.getNumero());
        politicaDB.setTipoPolitica(politica.getTipoPolitica());
        politicaDB.setAno(politica.getAno());
        politicaDB.setFechaActualizacion(politica.getFechaActualizacion());
        politicaDB.setUsuarioActualizacion(politica.getUsuarioActualizacion());    

        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(politicaDB));

    }

}
