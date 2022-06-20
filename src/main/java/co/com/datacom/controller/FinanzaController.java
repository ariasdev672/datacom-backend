package co.com.datacom.controller;

import java.awt.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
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

import co.com.datacom.entity.Finanza;
import co.com.datacom.service.IFinanzaService;

import javax.swing.*;

@RestController
@RequestMapping(value = "/finanza")
public class FinanzaController {
	
	@Autowired
	private IFinanzaService service;
	
	@GetMapping(value ="/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listar() throws Exception {
        return ResponseEntity.ok().body(this.service.listar());
    }

    @GetMapping(value ="/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listarPorId(@PathVariable("id") Long id) throws Exception {
        Optional<Finanza> oFinanza = this.service.listarPorId(id);
        if(oFinanza.isPresent()) {
            return ResponseEntity.ok().body(oFinanza.get());
        }
        return ResponseEntity.notFound().build();
    }
    
    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Long> registrar(@RequestBody Finanza finanza) throws Exception {
        Long finanzaID = this.service.guardar(finanza);
        return ResponseEntity.status(HttpStatus.CREATED).body(finanzaID);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> modificar(@RequestBody Finanza finanza, @PathVariable("id") Long id) throws Exception {
        
        Optional<Finanza> oFinanza = this.service.listarPorId(id);

        if(!oFinanza.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        
        Finanza finanzaDB = oFinanza.get();
        finanzaDB.setTipoIndicadorFinanza(finanza.getTipoIndicadorFinanza());
        finanzaDB.setValor(finanza.getValor());
        finanzaDB.setPeriodo(finanza.getPeriodo());
        finanzaDB.setObservacion(finanza.getObservacion());
        finanzaDB.setFechaActualizacion(finanza.getFechaActualizacion()); 
        finanzaDB.setUsuarioActualizacion(finanza.getUsuarioActualizacion());  

        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(finanzaDB));

    }

}
