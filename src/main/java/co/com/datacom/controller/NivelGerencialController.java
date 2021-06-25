package co.com.datacom.controller;


import co.com.datacom.entity.NivelAdministrativo;
import co.com.datacom.entity.NivelGerencial;
import co.com.datacom.service.NivelAdministrativoService;
import co.com.datacom.service.NivelGerencialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RequestMapping(value = "/nivel-gerencial")
@RestController
public class NivelGerencialController {

    @Autowired
    private NivelGerencialService nivelGerencialService;


    @GetMapping(value ="/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listar() throws Exception {
        return ResponseEntity.ok().body(this.nivelGerencialService.listar());
    }

    @GetMapping(value ="/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listarPorId(@PathVariable("id") Long id) throws Exception {
        Optional<NivelGerencial> optionalNivelGerencial= this.nivelGerencialService.listarPorId(id);
        if(optionalNivelGerencial.isPresent()) {
            return ResponseEntity.ok().body(optionalNivelGerencial.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Long> registrar(@RequestBody NivelGerencial nivelGerencial) throws Exception {
        Long nivelGerencialID = this.nivelGerencialService.guardar(nivelGerencial);
        return ResponseEntity.status(HttpStatus.CREATED).body(nivelGerencialID);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> modificar(@RequestBody NivelGerencial nivelGerencial, @PathVariable("id") Long id) throws Exception {

        Optional<NivelGerencial> oNivelGerencial = nivelGerencialService.listarPorId(id);

        if(!oNivelGerencial.isPresent()) {
            return ResponseEntity.notFound().build();
        }

        NivelGerencial nivelGerencialBD = oNivelGerencial.get();
        nivelGerencial.setFechaCreacion(nivelGerencialBD.getFechaCreacion());
        nivelGerencial.setUsuarioCreacion(nivelGerencialBD.getUsuarioCreacion());
        nivelGerencial.setFechaActualizacion(nivelGerencialBD.getFechaActualizacion());
        nivelGerencial.setUsuarioActualizacion(nivelGerencialBD.getUsuarioActualizacion());

        return ResponseEntity.status(HttpStatus.CREATED).body(nivelGerencialService.guardar(nivelGerencial));

    }
}
