package co.com.datacom.controller;



import co.com.datacom.entity.Parametro;
import co.com.datacom.service.ParametroService;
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
@RequestMapping(value = "/parametro")
public class ParametroController {

    @Autowired
    private ParametroService parametroService;

    @GetMapping(value ="/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listar() throws Exception {
        return ResponseEntity.ok().body(this.parametroService.listar());
    }

    @GetMapping(value ="/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listarPorId(@PathVariable("id") Long id) throws Exception {
        Optional<Parametro> oParametro = this.parametroService.listarPorId(id);
        if(oParametro.isPresent()) {
            return ResponseEntity.ok().body(oParametro.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Long> registrar(@RequestBody Parametro parametro) throws Exception {
        Long parametroID = this.parametroService.guardar(parametro);
        return ResponseEntity.status(HttpStatus.CREATED).body(parametroID);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> modificar(@RequestBody Parametro parametro, @PathVariable("id") Long id) throws Exception {

        Optional<Parametro> oParametro = this.parametroService.listarPorId(id);

        if(!oParametro.isPresent()) {
            return ResponseEntity.notFound().build();
        }

        Parametro parametroDB = oParametro.get();
        parametroDB.setCodigo(parametro.getCodigo());
        parametroDB.setCategoria(parametro.getCategoria());
        parametroDB.setEstado(parametro.getEstado());
        parametroDB.setNombre(parametro.getNombre());
        parametroDB.setUsuarioActualizacion(parametro.getUsuarioActualizacion());

        return ResponseEntity.status(HttpStatus.CREATED).body(parametroService.guardar(parametroDB));

    }

    @GetMapping(value = "/categoria/{codigo}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Parametro>> listaParametroPorCategoria(@PathVariable("codigo") List<String> codigo){
    	System.out.println("Codigos: " + codigo);
        List<Parametro> listaParametroPorCategoria = new ArrayList<Parametro>();
        try {
            listaParametroPorCategoria = parametroService.findByCategoria(codigo);
        } catch (Exception exception){
        	System.err.println("Error: " + exception.getMessage());
            return new ResponseEntity<List<Parametro>>(listaParametroPorCategoria, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        return new ResponseEntity<>(listaParametroPorCategoria, HttpStatus.OK);
    }

}
