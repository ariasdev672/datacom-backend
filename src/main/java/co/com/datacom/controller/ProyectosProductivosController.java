package co.com.datacom.controller;

import co.com.datacom.entity.ProyectosProductivos;
import co.com.datacom.service.ProyectosProductivosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(value = "proyectos-productivos")
public class ProyectosProductivosController {

    @Autowired
    private ProyectosProductivosService proyectosProductivosService;

    @GetMapping(value = "/")
    public ResponseEntity<?> listar() throws Exception {
        return ResponseEntity.ok(proyectosProductivosService.listar());
    }

    @PostMapping(value = "/")
    public ResponseEntity<?> registrar(@RequestBody ProyectosProductivos proyectosProductivos) throws Exception {
        Long proyectoSProductivosID = proyectosProductivosService.guardar(proyectosProductivos);
        return ResponseEntity.status(HttpStatus.CREATED).body(proyectoSProductivosID);
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<?> actualizar(@RequestBody ProyectosProductivos proyectosProductivos, @PathVariable("id") Long id) throws Exception {
        Optional<ProyectosProductivos> optionalProyectosProductivos = proyectosProductivosService.listarPorId(id);

        if(!optionalProyectosProductivos.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        ProyectosProductivos proyectosProductivosDB = optionalProyectosProductivos.get();
        proyectosProductivosDB.setDescripcion(proyectosProductivos.getDescripcion());
        proyectosProductivosDB.setLinea(proyectosProductivos.getLinea());
        proyectosProductivosDB.setAvaluo(proyectosProductivos.getAvaluo());
        proyectosProductivosDB.setUsuarioActualizacion(proyectosProductivos.getUsuarioActualizacion());

        return ResponseEntity.status(HttpStatus.CREATED).body(proyectosProductivosService.guardar(proyectosProductivosDB));
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<?> listarPorId(@PathVariable("id") Long id) throws Exception {
        Optional<ProyectosProductivos> optionalProyectosProductivos = proyectosProductivosService.listarPorId(id);
        if(optionalProyectosProductivos.isPresent()) {
            return ResponseEntity.ok().body(optionalProyectosProductivos.get());
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping(value = "/jac/{id}")
    public ResponseEntity<?> listaPorJac(@PathVariable("id") Long id) {
        List<ProyectosProductivos> optionalProyectosProductivos = proyectosProductivosService.listarPorJac(id);
        if(optionalProyectosProductivos.size()>0) {
            return ResponseEntity.ok().body(optionalProyectosProductivos);
        }
        return ResponseEntity.notFound().build();
    }

}
