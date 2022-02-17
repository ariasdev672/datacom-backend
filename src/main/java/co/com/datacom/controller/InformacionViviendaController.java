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

import co.com.datacom.entity.InformacionVivienda;
import co.com.datacom.service.IInformacionViviendaService;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping(value = "/informacion-vivienda")
public class InformacionViviendaController {
	
	@Autowired
	private IInformacionViviendaService service;
	
	@GetMapping(value ="/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listar() throws Exception {
        return ResponseEntity.ok().body(this.service.listar());
    }

    @GetMapping(value ="/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listarPorId(@PathVariable("id") Long id) throws Exception {
        Optional<InformacionVivienda> oInformacionVivienda = this.service.listarPorId(id);
        if(oInformacionVivienda.isPresent()) {
            return ResponseEntity.ok().body(oInformacionVivienda.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Long> registrar(@RequestBody InformacionVivienda informacionVivienda) throws Exception {
    	log.info("Informacion Vivienda Guardar: " +  informacionVivienda.getEncuesta().getId() + " - " + informacionVivienda.getMaterialParedes().getNombre());
        Long informacionViviendaID = this.service.guardar(informacionVivienda);
        return ResponseEntity.status(HttpStatus.CREATED).body(informacionViviendaID);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> modificar(@RequestBody InformacionVivienda informacionVivienda, @PathVariable("id") Long id) throws Exception {
    	log.info("Informacion Vivienda Actualizar: " +  informacionVivienda.getEncuesta().getId() + " - " + informacionVivienda.getMaterialParedes().getNombre());
        Optional<InformacionVivienda> oInformacionVivienda = this.service.listarPorId(id);
        if(!oInformacionVivienda.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        InformacionVivienda informacionViviendaDB = oInformacionVivienda.get();
        informacionVivienda.setFechaCreacion(informacionViviendaDB.getFechaCreacion());
        informacionVivienda.setUsuarioCreacion(informacionViviendaDB.getUsuarioCreacion());

        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(informacionVivienda));

    }

}
