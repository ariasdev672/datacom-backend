package co.com.datacom.controller;

import co.com.datacom.service.impl.DepartamentoListServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/departamentos-list")
public class DepartamentosListController {

    @Autowired
    private DepartamentoListServiceImpl service;

    @GetMapping(value ="/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> index() throws Exception {
        return ResponseEntity.ok().body(service.listar());

    }

}
