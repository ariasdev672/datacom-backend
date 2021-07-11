package co.com.datacom.controller;

import java.util.ArrayList;
import java.util.List;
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

import co.com.datacom.entity.InfraestructuraSalud;
import co.com.datacom.entity.PersonaInfraestructuraSalud;
import co.com.datacom.entity.ServicioInfraestructuraSalud;
import co.com.datacom.service.IInfraestructuraSaludService;
import co.com.datacom.service.IPersonalInfraestructuraSaludService;
import co.com.datacom.service.IServicioInfraestructuraSaludService;

@RestController
@RequestMapping(value = "infrasalud")
public class InfraestructuraSaludController {
	
	@Autowired
	private IInfraestructuraSaludService service;
	
	@Autowired
	private IPersonalInfraestructuraSaludService personalService;
	
	@Autowired
	private IServicioInfraestructuraSaludService serviciosService;
	
	@GetMapping(value ="/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listar() throws Exception {
        return ResponseEntity.ok().body(this.service.listar());
    }

    @GetMapping(value ="/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listarPorId(@PathVariable("id") Long id) throws Exception {
        Optional<InfraestructuraSalud> oEcosistema = this.service.listarPorId(id);
        if(oEcosistema.isPresent()) {
            return ResponseEntity.ok().body(oEcosistema.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Long> registrar(@RequestBody InfraestructuraSalud infraSalud) throws Exception {
        Long infraSaludID = this.service.guardar(infraSalud);
        return ResponseEntity.status(HttpStatus.CREATED).body(infraSaludID);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> modificar(@RequestBody InfraestructuraSalud infraSalud, @PathVariable("id") Long id) throws Exception {

        Optional<InfraestructuraSalud> optionalInfraSalud = this.service.listarPorId(id);
        if(!optionalInfraSalud.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        InfraestructuraSalud infraSaludDB = optionalInfraSalud.get();
        infraSaludDB.setAreaConstruida(infraSalud.getAreaConstruida());
        infraSaludDB.setAreaTotal(infraSalud.getAreaTotal());
        infraSaludDB.setCelular(infraSalud.getCelular());
        infraSaludDB.setRadioTelefono(infraSalud.getRadioTelefono());
        infraSaludDB.setUsuarioActualizacion(infraSalud.getUsuarioActualizacion());

        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(infraSaludDB));

    }
    
    @GetMapping(value = "/{id}/personal")
    public ResponseEntity<?> listarPersonal(@PathVariable("id") Long id) throws Exception {
    	List<PersonaInfraestructuraSalud> personal = new ArrayList<>();
        try {
        	personal = personalService.listarPorIdInstitucion(id);
        } catch (Exception e) {
            System.err.println("error-->"+e.getMessage());
            return new ResponseEntity<List<PersonaInfraestructuraSalud>>(personal, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        return new ResponseEntity<List<PersonaInfraestructuraSalud>>(personal, HttpStatus.OK);
    }
    
    @GetMapping(value = "/{id}/servicios")
    public ResponseEntity<?> listarServicios(@PathVariable("id") Long id) throws Exception {
    	List<ServicioInfraestructuraSalud> servicioSalud = new ArrayList<>();
        try {
        	servicioSalud = serviciosService.listarPorIdInstitucion(id);
        } catch (Exception e) {
            System.err.println("error-->"+e.getMessage());
            return new ResponseEntity<List<ServicioInfraestructuraSalud>>(servicioSalud, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        return new ResponseEntity<List<ServicioInfraestructuraSalud>>(servicioSalud, HttpStatus.OK);
    }

}
