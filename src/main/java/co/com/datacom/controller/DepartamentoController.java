package co.com.datacom.controller;



import co.com.datacom.entity.Departamento;
import co.com.datacom.entity.Municipio;
import co.com.datacom.service.DepartamentoService;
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
@RequestMapping(value = "/departamento")
public class DepartamentoController {
    @Autowired
    private DepartamentoService departamentoService;
    
    @Autowired
    private MunicipioService municipioService;

    @GetMapping(value ="/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listar() throws Exception {
        return ResponseEntity.ok().body(this.departamentoService.listar());
    }

    @GetMapping(value ="/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listarPorId(@PathVariable("id") Long id) throws Exception {
        Optional<Departamento> oParametro = this.departamentoService.listarPorId(id);
        if(oParametro.isPresent()) {
            return ResponseEntity.ok().body(oParametro.get());
        }
        return ResponseEntity.notFound().build();
    }   
    
    @GetMapping(value="/{id}/municipios", produces= MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Municipio>> listarMunicipios(@PathVariable("id") Long departamentoID) {
        List<Municipio> municipios = new ArrayList<>();
        try {
            System.out.println("idDepartamento-->"+departamentoID);
            municipios= municipioService.listarPorIdDepartamento(departamentoID);

        } catch (Exception e) {
            System.err.println("error-->"+e.getMessage());
            return new ResponseEntity<List<Municipio>>(municipios, HttpStatus.INTERNAL_SERVER_ERROR);

        }
        return new ResponseEntity<List<Municipio>>(municipios, HttpStatus.OK);
    }

    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Long> registrar(@RequestBody Departamento departamento) throws Exception {
        Long parametroID = this.departamentoService.guardar(departamento);
        return ResponseEntity.status(HttpStatus.CREATED).body(parametroID);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> modificar(@RequestBody Departamento departamento, @PathVariable("id") Long id) throws Exception {

        Optional<Departamento> oDepartamento = this.departamentoService.listarPorId(id);

        if(!oDepartamento.isPresent()) {
            return ResponseEntity.notFound().build();
        }

        Departamento departamentoDB = oDepartamento.get();
        departamentoDB.setEstado(departamento.getEstado());
        departamentoDB.setCodigo(departamento.getCodigo());
        departamentoDB.setNombreDepartamento(departamento.getNombreDepartamento());
        departamentoDB.setPais(departamento.getPais());

        return ResponseEntity.status(HttpStatus.CREATED).body(departamentoService.guardar(departamentoDB));

    }
    @GetMapping(value="/pais/{idPais}", produces= MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Departamento>> listarPorPais(@PathVariable("idPais") Long idPais) {
        List<Departamento> departamentos = new ArrayList<>();
        try {
            departamentos= departamentoService.listarPorIdPais(idPais);
        } catch (Exception e) {
            System.out.println("error-->"+e.getMessage());
            return new ResponseEntity<List<Departamento>>(departamentos, HttpStatus.INTERNAL_SERVER_ERROR);

        }
        return new ResponseEntity<List<Departamento>>(departamentos, HttpStatus.OK);
    }
}
