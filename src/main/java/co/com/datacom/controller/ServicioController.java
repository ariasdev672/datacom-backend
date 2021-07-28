package co.com.datacom.controller;

import co.com.datacom.entity.CoberturaEnServicios;
import co.com.datacom.entity.Parametro;
import co.com.datacom.service.ParametroService;
import co.com.datacom.service.ServicioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(value = "/servicio")
public class ServicioController {
    @Autowired
    private ServicioService servicioService;

    @GetMapping(value ="/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listar() throws Exception {
        return ResponseEntity.ok().body(this.servicioService.listar());
    }

    @GetMapping(value ="/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listarPorId(@PathVariable("id") Long id) throws Exception {
        Optional<CoberturaEnServicios> oParametro = this.servicioService.listarPorId(id);
        if(oParametro.isPresent()) {
            return ResponseEntity.ok().body(oParametro.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Long> registrar(@RequestBody CoberturaEnServicios coberturaEnServicios) throws Exception {
        Long parametroID = this.servicioService.guardar(coberturaEnServicios);
        return ResponseEntity.status(HttpStatus.CREATED).body(parametroID);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> modificar(@RequestBody CoberturaEnServicios coberturaEnServicios, @PathVariable("id") Long id) throws Exception {

        Optional<CoberturaEnServicios> optionalCoberturaEnServicios = this.servicioService.listarPorId(id);
        if(!optionalCoberturaEnServicios.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        CoberturaEnServicios parametroDB = optionalCoberturaEnServicios.get();
        parametroDB.setAno(coberturaEnServicios.getAno());
        parametroDB.setEstado(coberturaEnServicios.getEstado());
        parametroDB.setCoberturaAlcantarillado(coberturaEnServicios.getCoberturaAlcantarillado());
        parametroDB.setAlcantarilladoRural(coberturaEnServicios.getAlcantarilladoRural());
        parametroDB.setAlcantarilladoUrbana(coberturaEnServicios.getAlcantarilladoUrbana());
        parametroDB.setCoberturaAcueducto(coberturaEnServicios.getCoberturaAcueducto());
        parametroDB.setAcueductoUrbano(coberturaEnServicios.getAcueductoUrbano());
        parametroDB.setAcueductoRural(coberturaEnServicios.getAcueductoRural());
        parametroDB.setCoberturaEnergiaElectrica(coberturaEnServicios.getCoberturaEnergiaElectrica());
        parametroDB.setEnergiaElectricaUrbana(coberturaEnServicios.getEnergiaElectricaUrbana());
        parametroDB.setEnergiaElectricaRural(coberturaEnServicios.getEnergiaElectricaRural());
        parametroDB.setCoberturaGasNatural(coberturaEnServicios.getCoberturaGasNatural());
        parametroDB.setGasNaturalUrbana(coberturaEnServicios.getGasNaturalUrbana());
        parametroDB.setGasNaturalRural(coberturaEnServicios.getGasNaturalRural());
        parametroDB.setCoberturaInternet(coberturaEnServicios.getCoberturaInternet());
        parametroDB.setInternetRural(coberturaEnServicios.getInternetRural());
        parametroDB.setInternetUrbana(coberturaEnServicios.getInternetUrbana());
        parametroDB.setFuente(coberturaEnServicios.getFuente());

        return ResponseEntity.status(HttpStatus.CREATED).body(servicioService.guardar(parametroDB));

    }


}
