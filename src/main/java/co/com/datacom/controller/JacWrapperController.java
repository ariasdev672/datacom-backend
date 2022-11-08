package co.com.datacom.controller;

import co.com.datacom.dto.JacWrapper;
import co.com.datacom.service.JacWrapperService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/jac-offline")
@RestController
public class JacWrapperController {

    @Autowired
    private JacWrapperService serviceJacWrapper;
    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> guardarPwa(@RequestBody JacWrapper jacWrapper){

        Long idJac = serviceJacWrapper.registrar(jacWrapper);
        return ResponseEntity.status(HttpStatus.CREATED).body(1);

    }
}
