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

import co.com.datacom.entity.Territorio;
import co.com.datacom.service.ITerritorioService;

@RestController
@RequestMapping(value = "/territorio")
public class TerritorioController {
	
	@Autowired
	private ITerritorioService service;
	
	@GetMapping(value ="/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listar() throws Exception {
        return ResponseEntity.ok().body(this.service.listar());
    }

    @GetMapping(value ="/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listarPorId(@PathVariable("id") Long id) throws Exception {
        Optional<Territorio> oTerritorio = this.service.listarPorId(id);
        if(oTerritorio.isPresent()) {
            return ResponseEntity.ok().body(oTerritorio.get());
        }
        return ResponseEntity.notFound().build();
    }
    
    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Long> registrar(@RequestBody Territorio territorio) throws Exception {
        Long territorioID = this.service.guardar(territorio);
        return ResponseEntity.status(HttpStatus.CREATED).body(territorioID);
    }
    
    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> modificar(@RequestBody Territorio territorio, @PathVariable("id") Long id) throws Exception {

        Optional<Territorio> oTerritorio = this.service.listarPorId(id);

        if(!oTerritorio.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        
        Territorio territorioDB = oTerritorio.get();
        territorioDB.setPlanDeOrdenamiento(territorio.getPlanDeOrdenamiento());
        territorioDB.setPlanDeOrdenamientoFile(territorio.getPlanDeOrdenamientoFile());
        territorioDB.setPlanDeGestionAmbiental(territorio.getPlanDeGestionAmbiental());
        territorioDB.setDelimitacionDeAreasProtegidas(territorio.getDelimitacionDeAreasProtegidas());
        territorioDB.setPlanDeOrdenamientoDeCuentasHidricas(territorio.getPlanDeOrdenamientoDeCuentasHidricas());
        territorioDB.setZonasForestalesProtectoras(territorio.getZonasForestalesProtectoras());
        territorioDB.setEnZonaDeParquesNaturales(territorio.getEnZonaDeParquesNaturales());
        territorioDB.setNombreParque(territorio.getNombreParque());
        territorioDB.setCatastroActualizado(territorio.getCatastroActualizado());
        territorioDB.setFechaActualizacion(territorio.getFechaActualizacion());
        territorioDB.setUsuarioActualizacion(territorio.getUsuarioActualizacion());
        territorioDB.setFuente(territorio.getFuente());

        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(territorioDB));

    }

}
