package co.com.datacom.controller;

import co.com.datacom.entity.ComiteEmergencia;
import co.com.datacom.service.ComiteDeEmergenciaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(value = "/comite-de-emergencia")
public class ComiteDeEmergenciaController {

    @Autowired
    private ComiteDeEmergenciaService comiteDeEmergenciaService;

    @GetMapping(value = "/")
    public ResponseEntity<?> listar() throws Exception {
        return ResponseEntity.ok(comiteDeEmergenciaService.listar());
    }

    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> registrar(@RequestBody ComiteEmergencia comiteEmergencia) throws Exception {
        Long comiteEmergenciaID = comiteDeEmergenciaService.guardar(comiteEmergencia);
        return ResponseEntity.status(HttpStatus.CREATED).body(comiteEmergenciaID);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> modificar(@RequestBody ComiteEmergencia comiteEmergencia, @PathVariable("id") Long id) throws Exception {
        Optional<ComiteEmergencia> optionalComiteEmergencia = comiteDeEmergenciaService.listarPorId(id);
        if (!optionalComiteEmergencia.isPresent()){
            return ResponseEntity.notFound().build();
        }
        ComiteEmergencia comiteEmergenciaDB = optionalComiteEmergencia.get();
        comiteEmergenciaDB.setNombreComite(comiteEmergencia.getNombreComite());
        comiteEmergenciaDB.setEncuesta(comiteEmergencia.getEncuesta());
        comiteEmergenciaDB.setUsuarioActualizacion(comiteEmergencia.getUsuarioActualizacion());
        return ResponseEntity.status(HttpStatus.CREATED).body(comiteDeEmergenciaService.guardar(comiteEmergenciaDB));
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<?> listarPorId(@PathVariable("id") Long id) throws Exception {
        Optional<ComiteEmergencia> optionalComiteEmergencia = comiteDeEmergenciaService.listarPorId(id);
        if (optionalComiteEmergencia.isPresent()){
            return ResponseEntity.ok(optionalComiteEmergencia.get());
        }
        return ResponseEntity.notFound().build();
    }
    @GetMapping(value = "/encuesta/{id}")
    public ResponseEntity<?> listarPorEncuesta(@PathVariable("id") Long id) throws Exception {
        return ResponseEntity.ok(comiteDeEmergenciaService.listarPorEncuesta(id));
    }

    }
