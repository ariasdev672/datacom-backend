package co.com.datacom.controller;


import co.com.datacom.entity.HabilidadesJac;
import co.com.datacom.service.HabilidadesJacService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RequestMapping(value = "/habilidades-jac")
@RestController
public class HabilidadesJacController {

    @Autowired
    private HabilidadesJacService habilidadesJacService;

    @GetMapping(value = "/")
    public ResponseEntity<?> listar() throws Exception {
        return ResponseEntity.ok().body(habilidadesJacService.listar());
    }

    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> registrar(@RequestBody HabilidadesJac habilidadesJac) throws Exception {
        Long habilidadesJACID = this.habilidadesJacService.guardar(habilidadesJac);
        return ResponseEntity.status(HttpStatus.CREATED).body(habilidadesJACID);
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<?> actualizar(@RequestBody HabilidadesJac habilidadesJac, @PathVariable("id") Long id) throws Exception {
        Optional<HabilidadesJac> optionalHabilidadesJac = habilidadesJacService.listarPorId(id);

        if(!optionalHabilidadesJac.isPresent()) {
            return ResponseEntity.notFound().build();
        }

        HabilidadesJac habilidadesJacDB = optionalHabilidadesJac.get();
        habilidadesJacDB.setEntidadQueCapacita(habilidadesJac.getEntidadQueCapacita());
        habilidadesJacDB.setTemaCapacitacion(habilidadesJac.getTemaCapacitacion());
        habilidadesJacDB.setUsuarioActualizacion(habilidadesJac.getUsuarioActualizacion());
        return ResponseEntity.status(HttpStatus.CREATED).body(habilidadesJacService.guardar(habilidadesJacDB));
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<?> listarPorId(@PathVariable("id") Long id) throws Exception {
        Optional<HabilidadesJac> optionalHabilidadesJac = habilidadesJacService.listarPorId(id);
        if(optionalHabilidadesJac.isPresent()) {
            return ResponseEntity.ok().body(optionalHabilidadesJac.get());
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping(value = "/jac/{id}")
    public ResponseEntity<?> listaPorJac(@PathVariable("id") Long id) {
        List<HabilidadesJac> habilidadesJac = habilidadesJacService.listaPorJac(id);
        if(habilidadesJac.size()>0) {
            return ResponseEntity.ok().body(habilidadesJac);
        }
        return ResponseEntity.notFound().build();
    }
}
