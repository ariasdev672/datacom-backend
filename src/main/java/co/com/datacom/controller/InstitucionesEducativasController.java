package co.com.datacom.controller;

import co.com.datacom.entity.InstitucionesEducativas;
import co.com.datacom.service.InstitucionesEducativasService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.awt.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(value = "instituciones-educativas")
public class InstitucionesEducativasController {

    @Autowired
    private InstitucionesEducativasService institucionesEducativasService;

    @GetMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listarInstitucionesEducativas() throws Exception {

        return ResponseEntity.ok().body(institucionesEducativasService.listar());
    }

    @PostMapping(value = "/")
    public ResponseEntity<?> registrar(@RequestBody InstitucionesEducativas institucionesEducativas) throws Exception {
    Long institicionEducativaID = institucionesEducativasService.guardar(institucionesEducativas);
    return ResponseEntity.status(HttpStatus.CREATED).body(institicionEducativaID);
    }

    @PutMapping(value = "/{id}",consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> modificar(@RequestBody InstitucionesEducativas institucionesEducativas, @PathVariable("id") Long id) throws Exception {
        Optional<InstitucionesEducativas> oInstucionEducativa = institucionesEducativasService.listarPorId(id);

        if (!oInstucionEducativa.isPresent()){
            return ResponseEntity.notFound().build();
        }
        InstitucionesEducativas institucionesEducativasDB = oInstucionEducativa.get();
        institucionesEducativas.setFechaActualizacion(institucionesEducativasDB.getFechaActualizacion());
        institucionesEducativas.setFechaCreacion(institucionesEducativasDB.getFechaCreacion());
        institucionesEducativas.setUsuarioActualizacion(institucionesEducativasDB.getUsuarioActualizacion());
        institucionesEducativas.setUsuarioCreacion(institucionesEducativasDB.getUsuarioCreacion());
        return ResponseEntity.status(HttpStatus.CREATED).body(institucionesEducativasService.guardar(institucionesEducativas));
    }
    @GetMapping(value = "/")
    public ResponseEntity<?> listarPorId(@PathVariable("id") Long id) throws Exception {
        Optional<InstitucionesEducativas>oInsticionesEducativa = institucionesEducativasService.listarPorId(id);
        if (oInsticionesEducativa.isPresent()){
            return ResponseEntity.ok().body(oInsticionesEducativa.get());
        }
        return ResponseEntity.notFound().build();
    }
}
