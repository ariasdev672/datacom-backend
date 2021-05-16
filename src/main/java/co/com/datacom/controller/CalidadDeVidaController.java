package co.com.datacom.controller;

import co.com.datacom.entity.CalidadDeVida;
import co.com.datacom.entity.Educacion;
import co.com.datacom.service.CalidadDeVidaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping(value = "/calidad-de-vida")
public class CalidadDeVidaController {


    @Autowired
    private CalidadDeVidaService calidadDeVidaService;

    @GetMapping(value ="/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listar() throws Exception {
        return ResponseEntity.ok().body(this.calidadDeVidaService.listar());
    }

    @GetMapping(value ="/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listarPorId(@PathVariable("id") Long id) throws Exception {
        Optional<CalidadDeVida> oParametro = this.calidadDeVidaService.listarPorId(id);
        if(oParametro.isPresent()) {
            return ResponseEntity.ok().body(oParametro.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Long> registrar(@RequestBody CalidadDeVida calidadDeVida) throws Exception {
        Long parametroID = this.calidadDeVidaService.guardar(calidadDeVida);
        return ResponseEntity.status(HttpStatus.CREATED).body(parametroID);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> modificar(@RequestBody Educacion educacion, @PathVariable("id") Long id) throws Exception {

        Optional<CalidadDeVida> oParametro = this.calidadDeVidaService.listarPorId(id);

        if(!oParametro.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        CalidadDeVida calidadDeVidaDB = oParametro.get();
        calidadDeVidaDB.setAno(educacion.getAno());
        calidadDeVidaDB.setEstado(educacion.getEstado());
        calidadDeVidaDB.setIpmRural(educacion.getCoberturaBrutaEducacionMedia());
        calidadDeVidaDB.setIpmTotal(educacion.getCoberturaNetaEducacionMedia());
        calidadDeVidaDB.setIpmUrbana(educacion.getCoberturaBrutaBasicaPrimaria());
        calidadDeVidaDB.setNbi_rural(educacion.getCoberturaNetaBasicaPrimaria());
        calidadDeVidaDB.setNbi_urbano(educacion.getCoberturaBrutaBasicaSecundaria());
        calidadDeVidaDB.setPcmRural(educacion.getCoberturaNetaBasicaSecundaria());
        calidadDeVidaDB.setPcmUrbano(educacion.getCoberturaNetaTotal());

        return ResponseEntity.status(HttpStatus.CREATED).body(calidadDeVidaService.guardar(calidadDeVidaDB));

    }
}
