package co.com.datacom.controller;

import co.com.datacom.service.impl.MunicipioCoberturaEducacionServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/municipio-cobertura-educacion-list")
public class MunicipioCoberturaEducacionController {

    @Autowired
    private MunicipioCoberturaEducacionServiceImpl service;

    @GetMapping(value ="/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> index(@PathVariable("id") Long id) throws Exception {
        return ResponseEntity.ok().body(service.listar(id));
    }

    @GetMapping(value ="/{id}/pruebas-saber", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> pruebasSaber(@PathVariable("id") Long id) throws Exception {
        return ResponseEntity.ok().body(service.pruebasSaber(id));
    }
}
