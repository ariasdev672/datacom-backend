package co.com.datacom.controller;


import co.com.datacom.entity.PoblacionPorRangoDeEdad;
import co.com.datacom.service.PoblacionPorRangoEdadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;

@RestController
@RequestMapping(value = "/poblacion")
public class PoblacionPorRangoEdadController {

    @Autowired
    private PoblacionPorRangoEdadService poblacionPorRangoEdadService;

    @GetMapping(value ="/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listar() throws Exception {
        return ResponseEntity.ok().body(this.poblacionPorRangoEdadService.listar());
    }

    @GetMapping(value ="/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listarPorId(@PathVariable("id") Long id) throws Exception {
        Optional<PoblacionPorRangoDeEdad> oPoblacionPorRangoDeEdad = this.poblacionPorRangoEdadService.listarPorId(id);
        if(oPoblacionPorRangoDeEdad.isPresent()) {
            return ResponseEntity.ok().body(oPoblacionPorRangoDeEdad.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Long> registrar(@RequestBody PoblacionPorRangoDeEdad poblacionPorRangoDeEdad) throws Exception {
        Long parametroID = this.poblacionPorRangoEdadService.guardar(poblacionPorRangoDeEdad);
        return ResponseEntity.status(HttpStatus.CREATED).body(parametroID);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> modificar(@RequestBody PoblacionPorRangoDeEdad poblacionPorRangoDeEdad, @PathVariable("id") Long id) throws Exception {

        Optional<PoblacionPorRangoDeEdad> optionalPoblacionPorRangoDeEdad = this.poblacionPorRangoEdadService.listarPorId(id);

        if(!optionalPoblacionPorRangoDeEdad.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        
        System.out.println(poblacionPorRangoDeEdad.getAno());

        PoblacionPorRangoDeEdad poblacionPorRangoEdadDB = optionalPoblacionPorRangoDeEdad.get();
        
        poblacionPorRangoEdadDB.setAno(poblacionPorRangoDeEdad.getAno());
        poblacionPorRangoEdadDB.setDe0A4Anos(poblacionPorRangoDeEdad.getDe0A4Anos());
        poblacionPorRangoEdadDB.setDe5A9Anos(poblacionPorRangoDeEdad.getDe5A9Anos());
        poblacionPorRangoEdadDB.setDe10A14Anos(poblacionPorRangoDeEdad.getDe10A14Anos());
        poblacionPorRangoEdadDB.setDe15A19Anos(poblacionPorRangoDeEdad.getDe15A19Anos());
        poblacionPorRangoEdadDB.setDe20A24Anos(poblacionPorRangoDeEdad.getDe20A24Anos());
        poblacionPorRangoEdadDB.setDe25A29Anos(poblacionPorRangoDeEdad.getDe25A29Anos());
        poblacionPorRangoEdadDB.setDe30A34Anos(poblacionPorRangoDeEdad.getDe30A34Anos());
        poblacionPorRangoEdadDB.setDe35A39Anos(poblacionPorRangoDeEdad.getDe35A39Anos());
        poblacionPorRangoEdadDB.setDe40A44Anos(poblacionPorRangoDeEdad.getDe40A44Anos());
        poblacionPorRangoEdadDB.setDe45A49Anos(poblacionPorRangoDeEdad.getDe45A49Anos());
        poblacionPorRangoEdadDB.setDe50A54Anos(poblacionPorRangoDeEdad.getDe50A54Anos());
        poblacionPorRangoEdadDB.setDe55A59Anos(poblacionPorRangoDeEdad.getDe55A59Anos());
        poblacionPorRangoEdadDB.setDe60A64Anos(poblacionPorRangoDeEdad.getDe60A64Anos());
        poblacionPorRangoEdadDB.setDe65A69Anos(poblacionPorRangoDeEdad.getDe65A69Anos());
        poblacionPorRangoEdadDB.setDe70A74Anos(poblacionPorRangoDeEdad.getDe70A74Anos());
        poblacionPorRangoEdadDB.setDe75A79Anos(poblacionPorRangoDeEdad.getDe75A79Anos());
        poblacionPorRangoEdadDB.setMayorA80Anos(poblacionPorRangoDeEdad.getMayorA80Anos());
        poblacionPorRangoEdadDB.setFuente(poblacionPorRangoDeEdad.getFuente());
        return ResponseEntity.status(HttpStatus.CREATED).body(poblacionPorRangoEdadService.guardar(poblacionPorRangoEdadDB));

    }
    
    @DeleteMapping(value = "/{id}")
    public ResponseEntity<?> eliminar(@PathVariable("id") Long id) throws Exception {

        Optional<PoblacionPorRangoDeEdad> optionalPoblacionPorRangoDeEdad = this.poblacionPorRangoEdadService.listarPorId(id);

        if(!optionalPoblacionPorRangoDeEdad.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        this.poblacionPorRangoEdadService.eliminarPorId(id);
        return ResponseEntity.status(HttpStatus.CREATED).body(true);
    }



}
