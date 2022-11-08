package co.com.datacom.controller;


import co.com.datacom.entity.JuntaDirectivaJac;
import co.com.datacom.service.JuntaDIrectivaJacService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(value = "junta-directiva")
public class JuntaDirectivaController {

    @Autowired
    private JuntaDIrectivaJacService juntaDIrectivaJacService;

    @GetMapping(value = "/")
    public ResponseEntity<?> listar() throws Exception {
        return ResponseEntity.ok().body(juntaDIrectivaJacService.listar());
    }

    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> registrar(@RequestBody JuntaDirectivaJac juntaDirectivaJac) throws Exception {
        Long juntaDirectivaID = juntaDIrectivaJacService.guardar(juntaDirectivaJac);
        return ResponseEntity.status(HttpStatus.CREATED).body(juntaDirectivaID);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> actualizar(@RequestBody JuntaDirectivaJac juntaDirectivaJac, @PathVariable("id") Long id) throws Exception {
        Optional<JuntaDirectivaJac> optionalJuntaDirectivaJac = juntaDIrectivaJacService.listarPorId(id);

        if(!optionalJuntaDirectivaJac.isPresent()) {
            return ResponseEntity.notFound().build();
        }

        JuntaDirectivaJac juntaDirectivaJacDB = optionalJuntaDirectivaJac.get();
        juntaDirectivaJac.setFechaCreacion(juntaDirectivaJacDB.getFechaCreacion());
        juntaDirectivaJac.setUsuarioCreacion(juntaDirectivaJacDB.getUsuarioCreacion());

        return ResponseEntity.status(HttpStatus.CREATED).body(juntaDIrectivaJacService.guardar(juntaDirectivaJac));
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<?> listarPorId(@PathVariable("id") Long id) throws Exception {
        Optional<JuntaDirectivaJac> optionalJuntaDirectivaJac = juntaDIrectivaJacService.listarPorId(id);
        if(optionalJuntaDirectivaJac.isPresent()) {
            return ResponseEntity.ok().body(optionalJuntaDirectivaJac.get());
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping(value = "/jac/{id}")
    public ResponseEntity<?> listaPorJac(@PathVariable("id") Long id) {
        List<JuntaDirectivaJac> juntaDirectivaJac = juntaDIrectivaJacService.buscarPorJac(id);
        if(juntaDirectivaJac.size()>0) {
            return ResponseEntity.ok().body(juntaDirectivaJac);
        }
        return ResponseEntity.notFound().build();
    }

}
