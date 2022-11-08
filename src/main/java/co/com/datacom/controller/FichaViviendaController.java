package co.com.datacom.controller;


import co.com.datacom.entity.Categoria;
import co.com.datacom.entity.FichaVivienda;
import co.com.datacom.service.FichaViviendaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping(value = "/ficha-vivienda")
public class FichaViviendaController {


    @Autowired
    private FichaViviendaService fichaViviendaService;

    @GetMapping(value ="/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listar() throws Exception {
        return ResponseEntity.ok().body(this.fichaViviendaService.listar());
    }

    @GetMapping(value ="/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listarPorId(@PathVariable("id") Long id) throws Exception {
        Optional<FichaVivienda> oFichaVivienda = this.fichaViviendaService.listarPorId(id);
        if(oFichaVivienda.isPresent()) {
            return ResponseEntity.ok().body(oFichaVivienda.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Long> registrar(@RequestBody FichaVivienda fichaVivienda) throws Exception {
        Long categoriaID = this.fichaViviendaService.guardar(fichaVivienda);
        return ResponseEntity.status(HttpStatus.CREATED).body(categoriaID);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> modificar(@RequestBody FichaVivienda fichaVivienda, @PathVariable("id") Long id) throws Exception {

        Optional<FichaVivienda> oFichaVivienda = this.fichaViviendaService.listarPorId(id);

        if(!oFichaVivienda.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(fichaViviendaService.guardar(fichaVivienda));

    }


}
