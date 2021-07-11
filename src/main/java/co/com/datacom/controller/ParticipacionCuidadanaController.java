package co.com.datacom.controller;


import co.com.datacom.entity.ParticipacionCiudadana;
import co.com.datacom.service.ParticipacionCuidadanaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(value = "/participacion-ciudadana")
public class ParticipacionCuidadanaController {

    @Autowired
    private ParticipacionCuidadanaService participacionCuidadanaService;
    @GetMapping(value = "/")
    public ResponseEntity<?> listar() throws Exception {
            return ResponseEntity.ok(participacionCuidadanaService.listar());
    }

    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> registrar(@RequestBody ParticipacionCiudadana participacionCiudadana) throws Exception {
        Long participacionCuidadanaID = participacionCuidadanaService.guardar(participacionCiudadana);
        return ResponseEntity.ok(participacionCuidadanaID);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> modificar(@RequestBody ParticipacionCiudadana participacionCiudadana, @PathVariable("id") Long id) throws Exception {
        Optional<ParticipacionCiudadana> optionalParticipacionCiudadana = participacionCuidadanaService.listarPorId(id);
        if (!optionalParticipacionCiudadana.isPresent()){
            return ResponseEntity.notFound().build();
        }

        ParticipacionCiudadana participacionCiudadanaDB = optionalParticipacionCiudadana.get();
        participacionCiudadanaDB.setTipoParticipacion(participacionCiudadana.getTipoParticipacion());
        participacionCiudadanaDB.setObservacion(participacionCiudadana.getObservacion());
        participacionCiudadanaDB.setEstado(participacionCiudadana.getEstado());
        participacionCiudadanaDB.setUsuarioActualizacion(participacionCiudadana.getUsuarioActualizacion());
        return ResponseEntity.status(HttpStatus.CREATED).body(participacionCuidadanaService.guardar(participacionCiudadanaDB));
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<?> listarPorId(@PathVariable("id") Long id) throws Exception {
        Optional<ParticipacionCiudadana> optionalParticipacionCiudadana = participacionCuidadanaService.listarPorId(id);
        if (optionalParticipacionCiudadana.isPresent()){
            return ResponseEntity.ok(optionalParticipacionCiudadana.get());
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping(value = "/encuesta/{id}")
    public ResponseEntity<?> listarPorEncuesta(@PathVariable("id") Long id) throws Exception {
        List<ParticipacionCiudadana> optionalParticipacionCiudadana = participacionCuidadanaService.listarPorEncuesta(id);
        if (optionalParticipacionCiudadana.size()>0){
            return ResponseEntity.ok(optionalParticipacionCiudadana);
        }
        return ResponseEntity.ok(optionalParticipacionCiudadana);
    }
}
