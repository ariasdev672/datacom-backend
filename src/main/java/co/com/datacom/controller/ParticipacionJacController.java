package co.com.datacom.controller;


import co.com.datacom.entity.ParticipacionJac;
import co.com.datacom.service.ParticipacionJacService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(value = "participacion-jac")
public class ParticipacionJacController {
    @Autowired
    private ParticipacionJacService participacionJacService;

    @GetMapping(value = "/")
    public ResponseEntity<?> listar() throws Exception {
        return ResponseEntity.ok().body(participacionJacService.listar());
    }

    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> registrar(@RequestBody ParticipacionJac participacionJac) throws Exception {
         Long participacionJACID = this.participacionJacService.guardar(participacionJac);
        return ResponseEntity.status(HttpStatus.CREATED).body(participacionJACID);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> actualizar(@RequestBody ParticipacionJac participacionJac, @PathVariable("id") Long id) throws Exception {
        Optional<ParticipacionJac> optionalParticipacionJac = participacionJacService.listarPorId(id);

        if(!optionalParticipacionJac.isPresent()) {
            return ResponseEntity.notFound().build();
        }

        ParticipacionJac participacionJacDB = optionalParticipacionJac.get();
        participacionJacDB.setEspacioParticipacion(participacionJac.getEspacioParticipacion());
        participacionJacDB.setUsuarioActualizacion(participacionJac.getUsuarioActualizacion());
        return ResponseEntity.status(HttpStatus.CREATED).body(participacionJacService.guardar(participacionJacDB));

    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<?> listarPorId(@PathVariable("id") Long id) throws Exception {
        Optional<ParticipacionJac> optionalParticipacionJac = participacionJacService.listarPorId(id);
        if(optionalParticipacionJac.isPresent()) {
            return ResponseEntity.ok().body(optionalParticipacionJac.get());
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping(value = "/jac/{id}")
    public ResponseEntity<?> listaPorJac(@PathVariable("id") Long id) {
        List<ParticipacionJac> participacionJac = participacionJacService.listarPorJac(id);
        if(participacionJac.size()>0) {
            return ResponseEntity.ok().body(participacionJac);
        }
        return ResponseEntity.notFound().build();
    }

}
