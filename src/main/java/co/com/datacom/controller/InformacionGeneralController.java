package co.com.datacom.controller;


import java.util.Optional;

import jakarta.persistence.Column;

// import org.jfree.util.Log;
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

import co.com.datacom.entity.InformacionGeneral;
import co.com.datacom.service.InformacionGeneralService;


@RestController
@RequestMapping(value = "/informacion_general")
public class InformacionGeneralController {

    @Autowired
    private InformacionGeneralService informacionGeneralService;

    @GetMapping(value ="/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listar() throws Exception {
        return ResponseEntity.ok().body(this.informacionGeneralService.listar());
    }

    @GetMapping(value ="/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listarPorId(@PathVariable("id") Long id) throws Exception {
        Optional<InformacionGeneral> oParametro = this.informacionGeneralService.listarPorId(id);
        if(oParametro.isPresent()) {
            return ResponseEntity.ok().body(oParametro.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Long> registrar(@RequestBody InformacionGeneral informacionGeneral) throws Exception {
//        System.out.println("guardar "+informacionGeneral.getMunicipio().getId());
    	// System.err.println(informacionGeneral.getFechaFundacion());
    	//Log.info("Guardar informacion General: " + informacionGeneral.getEncuesta().getId() + " - " + informacionGeneral.getDireccionVivienda());
        Long informacionGeneralID = this.informacionGeneralService.guardar(informacionGeneral);
        return ResponseEntity.status(HttpStatus.CREATED).body(informacionGeneralID);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> modificar(@RequestBody InformacionGeneral informacionGeneral, @PathVariable("id") Long id) throws Exception {
        System.out.println("actualizar "+informacionGeneral.toString());
        //Log.info("Guardar informacion General: " + informacionGeneral.getEncuesta().getId() + " - " + informacionGeneral.getDireccionVivienda());
        Optional<InformacionGeneral> oInformacionGeneral = this.informacionGeneralService.listarPorId(id);

        if(!oInformacionGeneral.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        
        System.err.println(informacionGeneral.getFechaFundacion());

        InformacionGeneral informacionGeneralDTO = oInformacionGeneral.get();
        informacionGeneralDTO.setEstado(informacionGeneral.getEstado());
        informacionGeneralDTO.setAltitud(informacionGeneral.getAltitud());
        //informacionGeneralDTO.setCategoria(informacionGeneral.getCategoria());
        informacionGeneralDTO.setDensidad(informacionGeneral.getDensidad());
        informacionGeneralDTO.setComposicion(informacionGeneral.getComposicion());
        informacionGeneralDTO.setEmblema(informacionGeneral.getEmblema());
        informacionGeneralDTO.setExtension(informacionGeneral.getExtension());
        informacionGeneralDTO.setFechaFundacion(informacionGeneral.getFechaFundacion());
        informacionGeneralDTO.setLimiteNorte(informacionGeneral.getLimiteNorte());
        informacionGeneralDTO.setLimiteOriente(informacionGeneral.getLimiteOriente());
        informacionGeneralDTO.setLimiteSur(informacionGeneral.getLimiteSur());
        informacionGeneralDTO.setLimiteOccidente(informacionGeneral.getLimiteOccidente());
//        informacionGeneralDTO.setMunicipio(informacionGeneral.getMunicipio());
        informacionGeneralDTO.setGentilicio(informacionGeneral.getGentilicio());
        informacionGeneralDTO.setNoAfro(informacionGeneral.getNoAfro());
        informacionGeneralDTO.setNoHombres(informacionGeneral.getNoHombres());
        informacionGeneralDTO.setNoIndigenas(informacionGeneral.getNoIndigenas());
        informacionGeneralDTO.setNoMujeres(informacionGeneral.getNoMujeres());
        informacionGeneralDTO.setPersonajeRepresentativo(informacionGeneral.getPersonajeRepresentativo());
        informacionGeneralDTO.setPoblacionRural(informacionGeneral.getPoblacionRural());
        informacionGeneralDTO.setRegion(informacionGeneral.getRegion());
        informacionGeneralDTO.setTasaFecundidad(informacionGeneral.getTasaFecundidad());
        informacionGeneralDTO.setTasaNatalidad(informacionGeneral.getTasaNatalidad());
        informacionGeneralDTO.setPoblacionUrbana(informacionGeneral.getPoblacionUrbana());
        
        informacionGeneralDTO.setDireccionAlcaldia(informacionGeneral.getDireccionAlcaldia());
        informacionGeneralDTO.setNumeroFuncionarios(informacionGeneral.getNumeroFuncionarios());
        informacionGeneralDTO.setTelefono(informacionGeneral.getTelefono());
        informacionGeneralDTO.setHorarioDeAtencion(informacionGeneral.getHorarioDeAtencion());
        informacionGeneralDTO.setCorreo(informacionGeneral.getCorreo());
        informacionGeneralDTO.setPaginaWeb(informacionGeneral.getPaginaWeb());
        informacionGeneralDTO.setPaginaDeFacebook(informacionGeneral.getPaginaDeFacebook());
        
        informacionGeneralDTO.setAlcalde(informacionGeneral.getAlcalde());
        informacionGeneralDTO.setPartidoPolitico(informacionGeneral.getPartidoPolitico());
        informacionGeneralDTO.setTelefonoAlcalde(informacionGeneral.getTelefonoAlcalde());
        informacionGeneralDTO.setCorreoAlcalde(informacionGeneral.getCorreoAlcalde());
        
        informacionGeneralDTO.setPorcentajeElecciones(informacionGeneral.getPorcentajeElecciones());
        informacionGeneralDTO.setTotalVotosAlcalde(informacionGeneral.getTotalVotosAlcalde());
        informacionGeneralDTO.setPorcentajeVotos(informacionGeneral.getPorcentajeVotos());
        
        informacionGeneralDTO.setProductoArtesanal(informacionGeneral.getProductoArtesanal());
        informacionGeneralDTO.setRiquesaNatural(informacionGeneral.getRiquesaNatural());
        informacionGeneralDTO.setExpresionCultural(informacionGeneral.getExpresionCultural());
        informacionGeneralDTO.setExpresionArtistica(informacionGeneral.getExpresionArtistica());
        
        informacionGeneralDTO.setNoManzanas(informacionGeneral.getNoManzanas());
        informacionGeneralDTO.setDistanciaTiempo(informacionGeneral.getDistanciaTiempo());
        informacionGeneralDTO.setDistanciaKm(informacionGeneral.getDistanciaKm());
        informacionGeneralDTO.setLongitudOleoducto(informacionGeneral.getLongitudOleoducto());
        informacionGeneralDTO.setNombreInspector(informacionGeneral.getNombreInspector());
        informacionGeneralDTO.setDireccionInspector(informacionGeneral.getDireccionInspector());
        informacionGeneralDTO.setTelefonoInspector(informacionGeneral.getTelefonoInspector());
        informacionGeneralDTO.setPromedio_personas_hogar(informacionGeneral.getPromedio_personas_hogar());
        informacionGeneralDTO.setTieneComiteEmergencia(informacionGeneral.getTieneComiteEmergencia());
        
        informacionGeneralDTO.setFuenteInfoGeneral(informacionGeneral.getFuenteInfoGeneral());
        informacionGeneralDTO.setFuenteDemografia(informacionGeneral.getFuenteDemografia());
        informacionGeneralDTO.setFuenteInfoAlcaldia(informacionGeneral.getFuenteInfoAlcaldia());
        informacionGeneralDTO.setFuenteInfoOrganizaciones(informacionGeneral.getFuenteInfoOrganizaciones());
        informacionGeneralDTO.setFuenteInfoInfraestructura(informacionGeneral.getFuenteInfoInfraestructura());
        informacionGeneralDTO.setFuenteInfoPlanDesarrollo(informacionGeneral.getFuenteInfoPlanDesarrollo());
        informacionGeneralDTO.setFuenteInfoFinanzas(informacionGeneral.getFuenteInfoFinanzas());
        informacionGeneralDTO.setFuenteInfoIndicadores(informacionGeneral.getFuenteInfoIndicadores());
        informacionGeneralDTO.setFuenteInfoParticipacion(informacionGeneral.getFuenteInfoParticipacion());
        informacionGeneralDTO.setFuenteInfoMedios(informacionGeneral.getFuenteInfoMedios());
                
        informacionGeneralDTO.setFechaActualizacion(informacionGeneral.getFechaActualizacion());
        informacionGeneralDTO.setUsuarioActualizacion(informacionGeneral.getUsuarioActualizacion());

        return ResponseEntity.status(HttpStatus.CREATED).body(informacionGeneralService.guardar(informacionGeneralDTO));
    }

}
