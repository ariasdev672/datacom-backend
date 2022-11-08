package co.com.datacom.controller;

import co.com.datacom.entity.IntegrantesComiteEmergencia;
import co.com.datacom.entity.PersonalInstitucionEducativa;
import co.com.datacom.service.IIntegranteComiteEmergenciaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(value = "personal-comite-de-emergencia")
public class IntegranteComiteEmergenciaController {

    @Autowired
    private IIntegranteComiteEmergenciaService iIntegranteComiteEmergenciaService;

    @GetMapping(value = "/")
    public ResponseEntity<?> listar() throws Exception {
        return ResponseEntity.ok(iIntegranteComiteEmergenciaService.listar());
    }

    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> registrar(@RequestBody IntegrantesComiteEmergencia integrantesComiteEmergencia) throws Exception {
        Long integranteComiteEmergenciaDB = iIntegranteComiteEmergenciaService.guardar(integrantesComiteEmergencia);
        return ResponseEntity.ok(integranteComiteEmergenciaDB);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> modificar(@RequestBody IntegrantesComiteEmergencia integrantesComiteEmergencia, @PathVariable("id") Long id) throws Exception {
        Optional<IntegrantesComiteEmergencia> optionalIntegrantesComiteEmergencia = iIntegranteComiteEmergenciaService.listarPorId(id);
        if (!optionalIntegrantesComiteEmergencia.isPresent()) {
            return ResponseEntity.notFound().build();
        }

        IntegrantesComiteEmergencia integrantesComiteEmergenciaBD = optionalIntegrantesComiteEmergencia.get();
        integrantesComiteEmergenciaBD.setNombre(integrantesComiteEmergencia.getNombre());
        integrantesComiteEmergenciaBD.setPrimerApellido(integrantesComiteEmergencia.getPrimerApellido());
        integrantesComiteEmergenciaBD.setSegundoApellido(integrantesComiteEmergencia.getSegundoApellido());
        integrantesComiteEmergenciaBD.setDireccion(integrantesComiteEmergencia.getDireccion());
        integrantesComiteEmergenciaBD.setEstado(integrantesComiteEmergencia.getEstado());
        integrantesComiteEmergenciaBD.setTelefono(integrantesComiteEmergencia.getTelefono());

        return ResponseEntity.ok(iIntegranteComiteEmergenciaService.guardar(integrantesComiteEmergenciaBD));

    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<?> listarPorId(@PathVariable("id") Long id) throws Exception {
        Optional<IntegrantesComiteEmergencia> optionalIntegrantesComiteEmergencia = iIntegranteComiteEmergenciaService.listarPorId(id);
        if (optionalIntegrantesComiteEmergencia.isPresent()) {
            return ResponseEntity.ok(optionalIntegrantesComiteEmergencia.get());
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping(value = "/{id}/comite")
    public ResponseEntity<?> listarPorComite(@PathVariable("id") Long id) throws Exception {
        List<IntegrantesComiteEmergencia> optionalIntegrantesComiteEmergencia = iIntegranteComiteEmergenciaService.listarPorComite(id);
            return ResponseEntity.ok(optionalIntegrantesComiteEmergencia);
    }
    @DeleteMapping(value = "/{id}")
    public ResponseEntity<?> eliminar(@PathVariable("id") Long id) throws Exception {
        Optional<IntegrantesComiteEmergencia> optionalIntegrantesComiteEmergencia = iIntegranteComiteEmergenciaService.listarPorId(id);
        System.out.println("llego al controlador delete");
        if (!optionalIntegrantesComiteEmergencia.isPresent()){
            return ResponseEntity.notFound().build();
        }
        this.iIntegranteComiteEmergenciaService.eliminarPorId(id);
        return ResponseEntity.status(HttpStatus.OK).body(true);
    }
}
