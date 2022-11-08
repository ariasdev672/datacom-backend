package co.com.datacom.controller;



import java.util.ArrayList;
import java.util.List;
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

import co.com.datacom.entity.Comunidad;
import co.com.datacom.entity.Municipio;
import co.com.datacom.service.IComunidadService;
import co.com.datacom.service.MunicipioService;
import co.com.datacom.service.impl.ComunidadServiceImpl;

@RestController
@RequestMapping(value = "/municipio")
public class MunicipioController {
    @Autowired
    private MunicipioService municipioService;
    
    @Autowired
    private IComunidadService iComunidadService;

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
    
    @GetMapping(value="/{id}/comunidades", produces= MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Comunidad>> listarComunidades(@PathVariable("id") Long municipioID) {
        List<Comunidad> comunidades = new ArrayList<>();
        try {
            System.out.println("idDepartamento-->"+municipioID);
            comunidades = iComunidadService.listarPorMunicipioId(municipioID);

        } catch (Exception e) {
            System.err.println("error-->"+e.getMessage());
            return new ResponseEntity<List<Comunidad>>(comunidades, HttpStatus.INTERNAL_SERVER_ERROR);

        }
        return new ResponseEntity<List<Comunidad>>(comunidades, HttpStatus.OK);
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

}
