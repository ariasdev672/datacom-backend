package co.com.datacom.controller;


import co.com.datacom.entity.Departamento;
import co.com.datacom.entity.Pais;
import co.com.datacom.service.DepartamentoService;
import co.com.datacom.service.PaisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(value = "/pais")
public class PaisController {
    @Autowired
    private PaisService paisService;
    
    @Autowired
    private DepartamentoService departamentoService;

    @GetMapping(value ="/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listar() throws Exception {
        return ResponseEntity.ok().body(this.paisService.listar());
    }

    @GetMapping(value ="/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listarPorId(@PathVariable("id") Long id) throws Exception {
        Optional<Pais> oParametro = this.paisService.listarPorId(id);
        if(oParametro.isPresent()) {
            return ResponseEntity.ok().body(oParametro.get());
        }
        return ResponseEntity.notFound().build();
    }
    
    @GetMapping(value="/{id}/departamentos", produces= MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Departamento>> listarPorPais(@PathVariable("id") Long paisID) {
        List<Departamento> departamentos = new ArrayList<>();
        try {
            departamentos= departamentoService.listarPorIdPais(paisID);
        } catch (Exception e) {
            System.out.println("error-->"+e.getMessage());
            return new ResponseEntity<List<Departamento>>(departamentos, HttpStatus.INTERNAL_SERVER_ERROR);

        }
        return new ResponseEntity<List<Departamento>>(departamentos, HttpStatus.OK);
    }

    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Long> registrar(@RequestBody Pais parametro) throws Exception {
        Long parametroID = this.paisService.guardar(parametro);
        return ResponseEntity.status(HttpStatus.CREATED).body(parametroID);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> modificar(@RequestBody Pais pais, @PathVariable("id") Long id) throws Exception {

        Optional<Pais> oPais = this.paisService.listarPorId(id);

        if(!oPais.isPresent()) {
            return ResponseEntity.notFound().build();
        }

        Pais parametroDB = oPais.get();
        parametroDB.setEstado(pais.getEstado());
        parametroDB.setAbreviatura(pais.getAbreviatura());
        parametroDB.setNombrePais(pais.getNombrePais());
        parametroDB.setCodigoInternacional(pais.getCodigoInternacional());

        return ResponseEntity.status(HttpStatus.CREATED).body(paisService.guardar(parametroDB));

    }

}
