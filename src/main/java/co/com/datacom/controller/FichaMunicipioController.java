package co.com.datacom.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import co.com.datacom.service.IFichaMunicipioService;

@RestController
@RequestMapping(value = "/ficha-municipio")
public class FichaMunicipioController {
	
	@Autowired
    private IFichaMunicipioService fichaMunicipioService;
	
	@GetMapping(value ="/{id}/info-general", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> informacionGeneral(@PathVariable("id") Long id) throws Exception {        
		return ResponseEntity.ok().body(this.fichaMunicipioService.informacionGeneral(id));
    }
	
	@GetMapping(value ="/{id}/poblacion", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> poblacion(@PathVariable("id") Long id) throws Exception {
		return ResponseEntity.ok().body(this.fichaMunicipioService.poblacion(id));
    }
	
	@GetMapping(value ="/{id}/calidad-de-vida", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> calidad_vida(@PathVariable("id") Long id) throws Exception {
		return ResponseEntity.ok().body(this.fichaMunicipioService.calidadDeVida(id));
    }
	
	@GetMapping(value ="/{id}/viviendas", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> viviendas(@PathVariable("id") Long id) throws Exception {
		return ResponseEntity.ok().body(this.fichaMunicipioService.viviendas(id));
    }
	
	@GetMapping(value ="/{id}/educacion", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> educacion(@PathVariable("id") Long id) throws Exception {
		return ResponseEntity.ok().body(this.fichaMunicipioService.educacion(id));
    }
	
	@GetMapping(value ="/{id}/cobertura-servicios", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> coberturaServicio(@PathVariable("id") Long id) throws Exception {
		return ResponseEntity.ok().body(this.fichaMunicipioService.coberturaServicios(id));
    }
	
	@GetMapping(value ="/{id}/secretarias", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> secretarias(@PathVariable("id") Long id) throws Exception {
		return ResponseEntity.ok().body(this.fichaMunicipioService.secretarias(id));
    }
	
	@GetMapping(value ="/{id}/politicas", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> politicas(@PathVariable("id") Long id) throws Exception {
		return ResponseEntity.ok().body(this.fichaMunicipioService.politicas(id));
    }
	
	@GetMapping(value ="/{id}/organizaciones", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> organizaciones(@PathVariable("id") Long id) throws Exception {
		return ResponseEntity.ok().body(this.fichaMunicipioService.organizaciones(id));
    }
	
	@GetMapping(value ="/{id}/infraestructura", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> infraestrutura(@PathVariable("id") Long id) throws Exception {
		return ResponseEntity.ok().body(this.fichaMunicipioService.infraestructura(id));
    }
	
	@GetMapping(value ="/{id}/finanzas", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> finanzas(@PathVariable("id") Long id) throws Exception {
		return ResponseEntity.ok().body(this.fichaMunicipioService.finanzas(id));
    }
	
	@GetMapping(value ="/{id}/medio-comunicacion", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> medios(@PathVariable("id") Long id) throws Exception {
		return ResponseEntity.ok().body(this.fichaMunicipioService.mediosDeComunicacion(id));
    }
	
	@GetMapping(value ="/{id}/seguridad", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> seguridad(@PathVariable("id") Long id) throws Exception {
		return ResponseEntity.ok().body(this.fichaMunicipioService.seguridad(id));
    }
	
	@GetMapping(value ="/{id}/indicadores", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> indicadores(@PathVariable("id") Long id) throws Exception {
		return ResponseEntity.ok().body(this.fichaMunicipioService.indicador(id));
    }
	
	@GetMapping(value ="/{id}/territorio", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> territorio(@PathVariable("id") Long id) throws Exception {
		return ResponseEntity.ok().body(this.fichaMunicipioService.territorio(id));
    }
	
	@GetMapping(value ="/{id}/productos", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> productos(@PathVariable("id") Long id) throws Exception {
		return ResponseEntity.ok().body(this.fichaMunicipioService.productos(id));
    }
	
	@GetMapping(value ="/{id}/vias", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> vias(@PathVariable("id") Long id) throws Exception {
		return ResponseEntity.ok().body(this.fichaMunicipioService.vias(id));
    }
	
	@GetMapping(value ="/{id}/ecosistemas", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> ecosistemas(@PathVariable("id") Long id) throws Exception {
		return ResponseEntity.ok().body(this.fichaMunicipioService.ecosistemas(id));
    }
	
	@GetMapping(value ="/{id}/infrasalud", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> infraestructuraSalud(@PathVariable("id") Long id) throws Exception {
		return ResponseEntity.ok().body(this.fichaMunicipioService.infraestructuraSalud(id));
    }
	
	@GetMapping(value ="/{id}/atencion-poblacion-infantil", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> atencionPoblacionInfantil(@PathVariable("id") Long id) throws Exception {
		return ResponseEntity.ok().body(this.fichaMunicipioService.atencionPoblacionInfantil(id));
    }
	
	@GetMapping(value ="/{id}/programas-educativos", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> programasEducativos(@PathVariable("id") Long id) throws Exception {
		return ResponseEntity.ok().body(this.fichaMunicipioService.institucionesEducativas(id));
    }
	
	@GetMapping(value ="/{id}/detalle-autoevaluacion", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> detalleAutoevaluacion(@PathVariable("id") Long id) throws Exception {
		return ResponseEntity.ok().body(this.fichaMunicipioService.detalleAutoevaluacion(id));
    }
	
	@GetMapping(value ="/{id}/info-vivienda", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> infoVivienda(@PathVariable("id") Long id) throws Exception {
		return ResponseEntity.ok().body(this.fichaMunicipioService.infoVivienda(id));
    }
	
	@GetMapping(value ="/{id}/personas", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> integrantes(@PathVariable("id") Long id) throws Exception {
		return ResponseEntity.ok().body(this.fichaMunicipioService.integrantes(id));
    }
	
	@GetMapping(value ="/{id}/productos-vivienda", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> productosVivienda(@PathVariable("id") Long id) throws Exception {
		return ResponseEntity.ok().body(this.fichaMunicipioService.productosVivienda(id));
    }

}
