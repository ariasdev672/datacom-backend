package co.com.datacom.controller;

import co.com.datacom.entity.Educacion;
import co.com.datacom.entity.Parametro;
import co.com.datacom.service.EducacionService;
import co.com.datacom.service.ParametroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping(value = "/educacion")
public class EducacionController {

    @Autowired
    private EducacionService educacionService;

    @GetMapping(value = "/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listar() throws Exception {
        return ResponseEntity.ok().body(this.educacionService.listar());
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listarPorId(@PathVariable("id") Long id) throws Exception {
        Optional<Educacion> oParametro = this.educacionService.listarPorId(id);
        if (oParametro.isPresent()) {
            return ResponseEntity.ok().body(oParametro.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Long> registrar(@RequestBody Educacion parametro) throws Exception {
        Long parametroID = this.educacionService.guardar(parametro);
        return ResponseEntity.status(HttpStatus.CREATED).body(parametroID);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> modificar(@RequestBody Educacion educacion, @PathVariable("id") Long id) throws Exception {

        Optional<Educacion> oParametro = this.educacionService.listarPorId(id);

        if (!oParametro.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        Educacion educacionDB = oParametro.get();
        educacionDB.setAno(educacion.getAno());
        educacionDB.setEstado(educacion.getEstado());
        educacionDB.setCoberturaBrutaEducacionMedia(educacion.getCoberturaBrutaEducacionMedia());
        educacionDB.setCoberturaNetaEducacionMedia(educacion.getCoberturaNetaEducacionMedia());
        educacionDB.setCoberturaBrutaBasicaPrimaria(educacion.getCoberturaBrutaBasicaPrimaria());
        educacionDB.setCoberturaNetaBasicaPrimaria(educacion.getCoberturaNetaBasicaPrimaria());
        educacionDB.setCoberturaBrutaBasicaSecundaria(educacion.getCoberturaBrutaBasicaSecundaria());
        educacionDB.setCoberturaNetaBasicaSecundaria(educacion.getCoberturaNetaBasicaSecundaria());
        educacionDB.setCoberturaNetaTotal(educacion.getCoberturaNetaTotal());
        educacionDB.setCoberturaBrutaTransicion(educacion.getCoberturaBrutaTransicion());
        educacionDB.setCoberturaNetaTransicion(educacion.getCoberturaNetaTransicion());
        educacionDB.setTasaDeAnalfabestismo(educacion.getTasaDeAnalfabestismo());
        educacionDB.setTasaDeAnalfabestismoUrbano(educacion.getTasaDeAnalfabestismoUrbano());
        educacionDB.setTasaDeAnalfabestismoRural(educacion.getTasaDeAnalfabestismoRural());
        educacionDB.setPuntajePromedioSaberLectura(educacion.getPuntajePromedioSaberLectura());
        educacionDB.setPuntajePromedioSaberMatematica(educacion.getPuntajePromedioSaberMatematica());
        educacionDB.setFuente(educacion.getFuente());
        
        return ResponseEntity.status(HttpStatus.CREATED).body(educacionService.guardar(educacionDB));

    }

}
