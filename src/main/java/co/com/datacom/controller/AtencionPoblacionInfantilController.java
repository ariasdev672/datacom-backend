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

import co.com.datacom.entity.AtencionPoblacionInfantil;
import co.com.datacom.service.IAtencionPoblacionInfantilService;

@RestController
@RequestMapping(value = "/atencion-poblacion-infantil")
public class AtencionPoblacionInfantilController {
	
	@Autowired
	private IAtencionPoblacionInfantilService service;
	
	@GetMapping(value ="/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listar() throws Exception {
        return ResponseEntity.ok().body(this.service.listar());
    }

    @GetMapping(value ="/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listarPorId(@PathVariable("id") Long id) throws Exception {
        Optional<AtencionPoblacionInfantil> oAInfantil = this.service.listarPorId(id);
        if(oAInfantil.isPresent()) {
            return ResponseEntity.ok().body(oAInfantil.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Long> registrar(@RequestBody AtencionPoblacionInfantil oAInfantil) throws Exception {
        Long oAInfantilID = this.service.guardar(oAInfantil);
        return ResponseEntity.status(HttpStatus.CREATED).body(oAInfantilID);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> modificar(@RequestBody AtencionPoblacionInfantil oAInfantil, @PathVariable("id") Long id) throws Exception {

        Optional<AtencionPoblacionInfantil> optionalAInfantil = this.service.listarPorId(id);
        if(!optionalAInfantil.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        
        AtencionPoblacionInfantil oAInfantilDB = optionalAInfantil.get();
        oAInfantilDB.setTipoPrograma(oAInfantil.getTipoPrograma());
        oAInfantilDB.setNoHogares(oAInfantil.getNoHogares());
        oAInfantilDB.setNoNina(oAInfantil.getNoNina());
        oAInfantilDB.setNoNino(oAInfantil.getNoNino());
        oAInfantilDB.setUsuarioActualizacion(oAInfantil.getUsuarioActualizacion());

        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(oAInfantilDB));

    }

}
