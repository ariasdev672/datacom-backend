package co.com.datacom.controller;

import co.com.datacom.service.impl.FilterMunicipiosByNameServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/buscar")
public class SearchMunicipiosByNameGetController {

    @Autowired
    private FilterMunicipiosByNameServiceImpl service;

    @GetMapping(value ="/municipios-list/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> lista(@RequestParam String filtro, Pageable pageable) throws Exception {
        System.out.println("Llega al controller de filter");
            return ResponseEntity.ok().body(service.all(filtro));

    }
}
