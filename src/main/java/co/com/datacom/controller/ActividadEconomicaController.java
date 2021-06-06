package co.com.datacom.controller;

import co.com.datacom.entity.ActividadEconomica;
import co.com.datacom.service.ActividadEconomicaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping(value = "/actividad-economica")
public class ActividadEconomicaController {
    @Autowired
    private ActividadEconomicaService actividadEconomicaService;

    @GetMapping(value = "/")
    public ResponseEntity<?> listar() throws Exception {
        return ResponseEntity.ok().body(actividadEconomicaService.listar());
    }

    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> registrar(@RequestBody ActividadEconomica actividadEconomica) throws Exception {
       Long actividadEconomicaId = actividadEconomicaService.guardar(actividadEconomica);
       return ResponseEntity.ok(actividadEconomicaId);
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<?> modificar(@RequestBody ActividadEconomica actividadEconomica, @PathVariable("id") Long id) throws Exception {
        Optional<ActividadEconomica> optionalActividadEconomica = actividadEconomicaService.listarPorId(id);

        if (!optionalActividadEconomica.isPresent()){
            return ResponseEntity.notFound().build();
        }
        ActividadEconomica actividadEconomicaDB = optionalActividadEconomica.get();
        actividadEconomicaDB.setActividadEconomica(actividadEconomica.getActividadEconomica());
        actividadEconomicaDB.setEncuesta(actividadEconomica.getEncuesta());
        return ResponseEntity.status(HttpStatus.CREATED).body(actividadEconomicaService.guardar(actividadEconomicaDB));
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<?> listarPorId(@PathVariable("id") Long id) throws Exception {
        Optional<ActividadEconomica> optionalActividadEconomica = actividadEconomicaService.listarPorId(id);

        if (optionalActividadEconomica.isPresent()){
            return ResponseEntity.ok(optionalActividadEconomica.get());
        }
        return ResponseEntity.notFound().build();
    }
}
