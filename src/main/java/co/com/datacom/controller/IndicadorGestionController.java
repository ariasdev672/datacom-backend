package co.com.datacom.controller;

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

import co.com.datacom.entity.IndicadoresDeGestion;
import co.com.datacom.service.IIndicadorGestionService;

@RestController
@RequestMapping(value = "/indicador")
public class IndicadorGestionController {
	
	@Autowired
	private IIndicadorGestionService service;
	
	@GetMapping(value ="/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listar() throws Exception {
        return ResponseEntity.ok().body(this.service.listar());
    }

    @GetMapping(value ="/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listarPorId(@PathVariable("id") Long id) throws Exception {
        Optional<IndicadoresDeGestion> oIndicador = this.service.listarPorId(id);
        if(oIndicador.isPresent()) {
            return ResponseEntity.ok().body(oIndicador.get());
        }
        return ResponseEntity.notFound().build();
    }
    
    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Long> registrar(@RequestBody IndicadoresDeGestion indicador) throws Exception {
        Long indicadorID = this.service.guardar(indicador);
        return ResponseEntity.status(HttpStatus.CREATED).body(indicadorID);
    }
    
    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> modificar(@RequestBody IndicadoresDeGestion indicador, @PathVariable("id") Long id) throws Exception {

        Optional<IndicadoresDeGestion> oIndicador = this.service.listarPorId(id);

        if(!oIndicador.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        
        IndicadoresDeGestion indicadorDB = oIndicador.get();
        indicadorDB.setIndiceDeDesempenoFiscal(indicador.getIndiceDeDesempenoFiscal());
        indicadorDB.setNivelDeDesempeno(indicador.getNivelDeDesempeno());
        indicadorDB.setIndiceDeFuncionamiento(indicador.getIndiceDeFuncionamiento());
        indicadorDB.setCumpleLimiteDeley(indicador.getCumpleLimiteDeley());
        indicadorDB.setDependenciaDetransferencia(indicador.getDependenciaDetransferencia());
        indicadorDB.setIndiceDeGestionYTransferencia(indicador.getIndiceDeGestionYTransferencia());
        indicadorDB.setIndiceDeResultado(indicador.getIndiceDeResultado());
        indicadorDB.setMedidorDesempenoMunicipal(indicador.getMedidorDesempenoMunicipal());
        indicadorDB.setNivelDesempenoMunicipal(indicador.getNivelDesempenoMunicipal());
        indicadorDB.setFechaActualizacion(indicador.getFechaActualizacion());
        indicadorDB.setUsuarioActualizacion(indicador.getUsuarioActualizacion());
        indicadorDB.setCategoria(indicador.getCategoria());
        indicadorDB.setFuente(indicador.getFuente());

        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(indicadorDB));

    }

}
