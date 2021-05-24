package co.com.datacom.service;

import java.util.List;

import co.com.datacom.entity.AdministracionPublica;
import co.com.datacom.entity.CalidadDeVida;
import co.com.datacom.entity.CoberturaEnServicios;
import co.com.datacom.entity.Educacion;
import co.com.datacom.entity.Finanza;
import co.com.datacom.entity.InformacionGeneral;
import co.com.datacom.entity.InfraestructuraPublica;
import co.com.datacom.entity.Organizaciones;
import co.com.datacom.entity.PoblacionPorRangoDeEdad;
import co.com.datacom.entity.PoliticasPublicas;
import co.com.datacom.entity.Vivienda;

public interface IFichaMunicipioService {
	
	InformacionGeneral informacionGeneral(Long municipioID);
	
	List<PoblacionPorRangoDeEdad> poblacion(Long municipioID);
	
	List<CalidadDeVida> calidadDeVida(Long municipioID);
	
	List<Vivienda> viviendas(Long municipioID);
	
	List<Educacion> educacion(Long municipioID);
	
	List<CoberturaEnServicios> coberturaServicios(Long municipioID);
	
	List<AdministracionPublica> secretarias(Long municipioID);
	
	List<PoliticasPublicas> politicas(Long municipioID);
	
	List<Organizaciones> organizaciones(Long municipioID);
	
	List<InfraestructuraPublica> infraestructura(Long municipioID);
	
	List<Finanza> finanzas(Long municipioID);

}
