package co.com.datacom.controller;

import co.com.datacom.entity.NivelAdministrativo;
import co.com.datacom.entity.Organizaciones;
import co.com.datacom.service.NivelAdministrativoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping(value = "/nivel-administrativo")
public class NivelAdministrativoController {

    @Autowired
    private NivelAdministrativoService nivelAdministrativoService;


    @GetMapping(value ="/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listar() throws Exception {
        return ResponseEntity.ok().body(this.nivelAdministrativoService.listar());
    }

    @GetMapping(value ="/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listarPorId(@PathVariable("id") Long id) throws Exception {
        Optional<NivelAdministrativo> oNivelAdministrativo = this.nivelAdministrativoService.listarPorId(id);
        if(oNivelAdministrativo.isPresent()) {
            return ResponseEntity.ok().body(oNivelAdministrativo.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Long> registrar(@RequestBody NivelAdministrativo nivelAdministrativo) throws Exception {
        Long nivelAdministrativoID = this.nivelAdministrativoService.guardar(nivelAdministrativo);
        return ResponseEntity.status(HttpStatus.CREATED).body(nivelAdministrativoID);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> modificar(@RequestBody NivelAdministrativo nivelAdministrativo, @PathVariable("id") Long id) throws Exception {

        Optional<NivelAdministrativo> oNivelAdministrativo = this.nivelAdministrativoService.listarPorId(id);

        if(!oNivelAdministrativo.isPresent()) {
            return ResponseEntity.notFound().build();
        }

        NivelAdministrativo nivelAdministrativoBD = oNivelAdministrativo.get();
        nivelAdministrativo.setFechaCreacion(nivelAdministrativoBD.getFechaCreacion());
        nivelAdministrativo.setUsuarioCreacion(nivelAdministrativoBD.getUsuarioCreacion());
        nivelAdministrativo.setFechaActualizacion(nivelAdministrativoBD.getFechaActualizacion());
        nivelAdministrativo.setUsuarioActualizacion(nivelAdministrativoBD.getUsuarioActualizacion());

        return ResponseEntity.status(HttpStatus.CREATED).body(nivelAdministrativoService.guardar(nivelAdministrativo));

    }
}
