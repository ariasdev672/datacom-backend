package co.com.datacom.controller;

import co.com.datacom.entity.Parametro;
import co.com.datacom.entity.Vivienda;
import co.com.datacom.service.ParametroService;
import co.com.datacom.service.ViviendaService;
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
@RequestMapping(value = "/vivienda")
public class ViviendaController {

    @Autowired
    private ViviendaService viviendaService;

    @GetMapping(value ="/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listar() throws Exception {
        return ResponseEntity.ok().body(this.viviendaService.listar());
    }

    @GetMapping(value ="/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listarPorId(@PathVariable("id") Long id) throws Exception {
        Optional<Vivienda> oParametro = this.viviendaService.listarPorId(id);
        if(oParametro.isPresent()) {
            return ResponseEntity.ok().body(oParametro.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Long> registrar(@RequestBody Vivienda vivienda) throws Exception {
        Long viviendaID = this.viviendaService.guardar(vivienda);
        return ResponseEntity.status(HttpStatus.CREATED).body(viviendaID);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> modificar(@RequestBody Vivienda vivienda, @PathVariable("id") Long id) throws Exception {

        Optional<Vivienda> oParametro = this.viviendaService.listarPorId(id);

        if(!oParametro.isPresent()) {
            return ResponseEntity.notFound().build();
        }

        Vivienda viviendaDB = oParametro.get();
        viviendaDB.setDeficitCualitativo(vivienda.getDeficitCualitativo());
        viviendaDB.setDeficitCuantitativo(vivienda.getDeficitCuantitativo());
        viviendaDB.setEstado(vivienda.getEstado());
        viviendaDB.setNumeroDeViviendasRurales(vivienda.getNumeroDeViviendasRurales());
        viviendaDB.setNumeroDeViviendasUrbanas(vivienda.getNumeroDeHogaresUrbanos());
        viviendaDB.setNumeroDeHogaresRurales(vivienda.getNumeroDeHogaresRurales());
        viviendaDB.setNumeroDeHogaresUrbanos(vivienda.getNumeroDeHogaresUrbanos());
        viviendaDB.setFuente(vivienda.getFuente());

        return ResponseEntity.status(HttpStatus.CREATED).body(viviendaService.guardar(viviendaDB));

    }


}
