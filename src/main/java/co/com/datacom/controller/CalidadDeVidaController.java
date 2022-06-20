package co.com.datacom.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import co.com.datacom.entity.CalidadDeVida;
import co.com.datacom.service.CalidadDeVidaService;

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
    public ResponseEntity<?> modificar(@RequestBody CalidadDeVida calidadVida, @PathVariable("id") Long id) throws Exception {

        Optional<CalidadDeVida> oParametro = this.calidadDeVidaService.listarPorId(id);

        if(!oParametro.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        CalidadDeVida calidadDeVidaDB = oParametro.get();
        calidadDeVidaDB.setAno(calidadVida.getAno());
        calidadDeVidaDB.setEstado(calidadVida.getEstado());
        calidadDeVidaDB.setIpmRural(calidadVida.getIpmRural());
        calidadDeVidaDB.setIpmTotal(calidadVida.getIpmTotal());
        calidadDeVidaDB.setIpmUrbana(calidadVida.getIpmUrbana());
        calidadDeVidaDB.setNbi_rural(calidadVida.getNbi_rural());
        calidadDeVidaDB.setNbi_urbano(calidadVida.getNbi_urbano());
        calidadDeVidaDB.setPcmRural(calidadVida.getPcmRural());
        calidadDeVidaDB.setPcmUrbano(calidadVida.getPcmUrbano());
        calidadDeVidaDB.setPcm(calidadVida.getPcm());
        calidadDeVidaDB.setNoPersonasContributivo(calidadVida.getNoPersonasContributivo());
        calidadDeVidaDB.setNoPersonasSubsidiado(calidadVida.getNoPersonasSubsidiado());
        calidadDeVidaDB.setFuente(calidadVida.getFuente());

        return ResponseEntity.status(HttpStatus.CREATED).body(calidadDeVidaService.guardar(calidadDeVidaDB));

    }
}
