package co.com.datacom.service.impl;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.com.datacom.dto.FichaMunicipioDTO;
import co.com.datacom.entity.Encuesta;
import co.com.datacom.entity.PoblacionPorRangoDeEdad;
import co.com.datacom.service.IEncuestaService;

@Service
public class ReporteFichaMunicipioGet {
	
	@Autowired
	private IEncuestaService service;
	
	public FichaMunicipioDTO getFicha(Long id) throws Exception {
		
		FichaMunicipioDTO ficha;
		
		Optional<Encuesta> oEncuesta = service.listarPorId(id);
		if(oEncuesta.isPresent()) {
			Encuesta e = oEncuesta.get();
			ficha = FichaMunicipioDTO.builder()
					.id(e.getId())
					.alcalde(e.getInformacionGeneral().getAlcalde())
					.municipio(e.getInformacionGeneral().getMunicipio().getNombreMunicipio())
					.departamento(e.getInformacionGeneral().getMunicipio().getDepartamento().getNombreDepartamento())
					.extension(e.getInformacionGeneral().getExtension())
					.categoria(e.getIndicadores().getCategoria())
					.totalPoblacion(e.getInformacionGeneral().getPoblacionRural()+e.getInformacionGeneral().getPoblacionUrbana())
					.poblacionUrbana(e.getInformacionGeneral().getPoblacionUrbana())
					.poblacionRural(e.getInformacionGeneral().getPoblacionRural())
					.composicion(e.getInformacionGeneral().getComposicion())
					.poblacionActiva(this.getPoblacionActiva(e.getPoblacionPorRangoDeEdads()))
					.poblacionInactiva(this.getPoblacionInactiva(e.getPoblacionPorRangoDeEdads()))
					.poblacionRango(this.getDataPoblacion(e.getPoblacionPorRangoDeEdads()))
					.poblacionIndigena(e.getInformacionGeneral().getNoIndigenas())
					.poblacionAfro(e.getInformacionGeneral().getNoAfro())
					.tasaFecundidad(e.getInformacionGeneral().getTasaFecundidad())
					.tasaNatalidad(e.getInformacionGeneral().getTasaNatalidad())
					.ipmUrbano(e.getCalidadVida().getIpmUrbana())
					.ipmRural(e.getCalidadVida().getIpmRural())
					.nbiUrbano(e.getCalidadVida().getNbi_urbano())
					.nbiRural(e.getCalidadVida().getNbi_rural())
					.pcmUrbano(e.getCalidadVida().getPcmUrbano())
					.pcmRural(e.getCalidadVida().getPcmRural())
					.coberturaNeta(e.getEducacion().getCoberturaNetaTotal())
					.coberturaBruta(e.getEducacion().getCoberturaBrutaTotal())
					.tasaAnalfabetismoUrbano(e.getEducacion().getTasaDeAnalfabestismoUrbano())
					.pruebaSaberMatematica(e.getEducacion().getPuntajePromedioSaberMatematica())
					.pruebaSaberLectura(e.getEducacion().getPuntajePromedioSaberLectura())
					.viviendasUrbanas(e.getVivienda().getNumeroDeViviendasUrbanas())
					.viviendasRurales(e.getVivienda().getNumeroDeViviendasRurales())
					.hogaresUrbanos(e.getVivienda().getNumeroDeHogaresUrbanos())
					.hogaresRurales(e.getVivienda().getNumeroDeHogaresRurales())
					.deficitCualitativo(e.getVivienda().getDeficitCualitativo())
					.deficitCuantitativo(e.getVivienda().getDeficitCuantitativo())
					.tasaHomicidios(e.getSeguridad().getTasaHomicidios())
					.secretarias(e.getAdministracionPublica())
					.organizaciones(e.getOrganizaciones())
					.finanzas(e.getFinanzas())
					.productos(e.getProductos())
					.indicadores(e.getIndicadores())
					.build();
			return ficha;
		}
		
		return null;
		
	}
	
	public double getPoblacionActiva(PoblacionPorRangoDeEdad poblacion) {
		double pobActiva = poblacion.getDe15A19Anos() + poblacion.getDe20A24Anos() + poblacion.getDe25A29Anos()
		+ poblacion.getDe30A34Anos() + poblacion.getDe35A39Anos() + poblacion.getDe40A44Anos()
		+ poblacion.getDe45A49Anos() + poblacion.getDe50A54Anos() + poblacion.getDe55A59Anos();
		
		return pobActiva;
	}
	
	public double getPoblacionInactiva(PoblacionPorRangoDeEdad poblacion) {
		double pobInactiva = poblacion.getDe0A4Anos() + poblacion.getDe5A9Anos() + poblacion.getDe10A14Anos()
		+ poblacion.getDe60A64Anos() + poblacion.getDe65A69Anos() + poblacion.getDe70A74Anos()
		+ poblacion.getDe75A79Anos() + poblacion.getMayorA80Anos();
		
		return pobInactiva;
	}
	
	public Map<String, String> getDataPoblacion(PoblacionPorRangoDeEdad poblacion){
		Map<String, String> data = new LinkedHashMap<String, String>();
		data.put("80 o más",poblacion.getMayorA80Anos().toString());
		data.put("75 - 79",poblacion.getDe75A79Anos().toString());
		data.put("70 - 74",poblacion.getDe70A74Anos().toString());
		data.put("65 - 69",poblacion.getDe0A4Anos().toString());
		data.put("60 - 64",poblacion.getDe0A4Anos().toString());
		data.put("55 - 59",poblacion.getDe0A4Anos().toString());
		data.put("50 - 54",poblacion.getDe0A4Anos().toString());
		data.put("45 - 49",poblacion.getDe0A4Anos().toString());
		data.put("40 - 44",poblacion.getDe0A4Anos().toString());
		data.put("35 - 39",poblacion.getDe0A4Anos().toString());
		data.put("30 - 34",poblacion.getDe5A9Anos().toString());
		data.put("25 - 29",poblacion.getDe25A29Anos().toString());
		data.put("20 - 24",poblacion.getDe20A24Anos().toString());
		data.put("15 - 19",poblacion.getDe15A19Anos().toString());
		data.put("10 - 14",poblacion.getDe10A14Anos().toString());
		data.put("5 - 9",poblacion.getDe5A9Anos().toString());
		data.put("0 - 4",poblacion.getDe0A4Anos().toString());		
		
		return data;
	}

}
