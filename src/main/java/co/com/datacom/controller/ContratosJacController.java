package co.com.datacom.controller;

import co.com.datacom.entity.ContratosJac;
import co.com.datacom.service.ContratosJacService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(value = "contratos-jac")
public class ContratosJacController {
    @Autowired
    private ContratosJacService contratosJacService;

    @GetMapping(value = "/")
    public ResponseEntity<?> listar() throws Exception {
        return ResponseEntity.ok().body(contratosJacService.listar());
    }

    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> registrar(@RequestBody ContratosJac contratosJac) throws Exception {
        Long contratoJacID = this.contratosJacService.guardar(contratosJac);
        return ResponseEntity.status(HttpStatus.CREATED).body(contratoJacID);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> actualizar(@RequestBody ContratosJac contratosJac, @PathVariable("id") Long id) throws Exception {
        Optional<ContratosJac> optionalContratosJac = contratosJacService.listarPorId(id);

        if(!optionalContratosJac.isPresent()) {
            return ResponseEntity.notFound().build();
        }

        ContratosJac contratosJacDB = optionalContratosJac.get();
        contratosJac.setUsuarioActualizacion(contratosJacDB.getUsuarioActualizacion());
        contratosJac.setFechaActualizacion(contratosJacDB.getFechaActualizacion());
        return ResponseEntity.status(HttpStatus.CREATED).body(contratosJacService.guardar(contratosJac));

    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<?> listarPorId(@PathVariable("id") Long id) throws Exception {
        Optional<ContratosJac> optionalContratosJac = contratosJacService.listarPorId(id);
        if(optionalContratosJac.isPresent()) {
            return ResponseEntity.ok().body(optionalContratosJac.get());
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping(value = "/jac/{id}")
    public ResponseEntity<?> listaPorJac(@PathVariable("id") Long id) {
        List<ContratosJac> contratosJac = contratosJacService.listaPorJac(id);
        if(contratosJac.size()>0) {
            return ResponseEntity.ok().body(contratosJac);
        }
        return ResponseEntity.notFound().build();
    }

}
