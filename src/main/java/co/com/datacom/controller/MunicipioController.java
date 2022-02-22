package co.com.datacom.controller;



import co.com.datacom.entity.Municipio;
import co.com.datacom.service.MunicipioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(value = "/municipio")
public class MunicipioController {
    @Autowired
    private MunicipioService municipioService;

    @GetMapping(value ="/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listar() throws Exception {
        return ResponseEntity.ok().body(this.municipioService.listar());
    }

    @GetMapping(value ="/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listarPorId(@PathVariable("id") Long id) throws Exception {
        Optional<Municipio> oParametro = this.municipioService.listarPorId(id);
        if(oParametro.isPresent()) {
            return ResponseEntity.ok().body(oParametro.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Long> registrar(@RequestBody Municipio municipio) throws Exception {
        Long parametroID = this.municipioService.guardar(municipio);
        return ResponseEntity.status(HttpStatus.CREATED).body(parametroID);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> modificar(@RequestBody Municipio municipio, @PathVariable("id") Long id) throws Exception {

        Optional<Municipio> oMunicipio = this.municipioService.listarPorId(id);

        if(!oMunicipio.isPresent()) {
            return ResponseEntity.notFound().build();
        }

        Municipio municipioDB = oMunicipio.get();
        municipioDB.setEstado(municipio.getEstado());
        municipioDB.setCodigoDane(municipio.getCodigoDane());
        municipioDB.setNombreMunicipio(municipio.getNombreMunicipio());
        municipioDB.setCodigoSucursal(municipio.getCodigoSucursal());
        municipioDB.setDepartamento(municipio.getDepartamento());

        return ResponseEntity.status(HttpStatus.CREATED).body(municipioService.guardar(municipioDB));

    }

    @GetMapping(value="/{idDepartamento}", produces= MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Municipio>> listarPorDepartamento(@PathVariable("idDepartamento") Long idDepartamento) {
        List<Municipio> municipios = new ArrayList<>();
        try {
            System.out.println("idDepartamento-->"+idDepartamento);
            municipios= municipioService.listarPorIdDepartamento(idDepartamento);

        } catch (Exception e) {
            System.err.println("error-->"+e.getMessage());
            return new ResponseEntity<List<Municipio>>(municipios, HttpStatus.INTERNAL_SERVER_ERROR);

        }
        return new ResponseEntity<List<Municipio>>(municipios, HttpStatus.OK);
    }

}
