package co.com.datacom.service;

import java.util.List;

import co.com.datacom.entity.AdministracionPublica;
import co.com.datacom.entity.AtencionPoblacionInfantil;
import co.com.datacom.entity.CalidadDeVida;
import co.com.datacom.entity.CoberturaEnServicios;
import co.com.datacom.entity.Ecosistema;
import co.com.datacom.entity.Educacion;
import co.com.datacom.entity.Finanza;
import co.com.datacom.entity.IcoDetalleAutoevaluacion;
import co.com.datacom.entity.IndicadoresDeGestion;
import co.com.datacom.entity.InformacionGeneral;
import co.com.datacom.entity.InformacionVivienda;
import co.com.datacom.entity.InfraestructuraPublica;
import co.com.datacom.entity.InfraestructuraSalud;
import co.com.datacom.entity.InstitucionesEducativas;
import co.com.datacom.entity.Integrante;
import co.com.datacom.entity.MediosDeComunicacion;
import co.com.datacom.entity.Organizaciones;
import co.com.datacom.entity.PoblacionPorRangoDeEdad;
import co.com.datacom.entity.PoliticasPublicas;
import co.com.datacom.entity.Producto;
import co.com.datacom.entity.ProductosVivienda;
import co.com.datacom.entity.Seguridad;
import co.com.datacom.entity.Territorio;
import co.com.datacom.entity.ViasAcceso;
import co.com.datacom.entity.Vivienda;

public interface IFichaMunicipioService {
	
	InformacionGeneral informacionGeneral(Long municipioID);
	
	PoblacionPorRangoDeEdad poblacion(Long municipioID);
	
	CalidadDeVida calidadDeVida(Long municipioID);
	
	Vivienda viviendas(Long municipioID);
	
	Educacion educacion(Long municipioID);
	
	CoberturaEnServicios coberturaServicios(Long municipioID);
	
	Seguridad seguridad(Long municipioID);
	
	InformacionVivienda infoVivienda(Long encuestaID);
	
	List<AdministracionPublica> secretarias(Long municipioID);
	
	List<PoliticasPublicas> politicas(Long municipioID);
	
	List<Organizaciones> organizaciones(Long municipioID);
	
	List<InfraestructuraPublica> infraestructura(Long municipioID);
	
	List<Finanza> finanzas(Long municipioID);
	
	IndicadoresDeGestion indicador(Long municipioID);
	
	Territorio territorio(Long municipioID);
	
	List<MediosDeComunicacion> mediosDeComunicacion(Long municipioID);
	
	List<Producto> productos(Long municipioID);
	
	List<ViasAcceso> vias(Long municipioID);
	
	List<Ecosistema> ecosistemas(Long encuestaID);
	
	List<InfraestructuraSalud> infraestructuraSalud(Long encuestaID);
	
	List<AtencionPoblacionInfantil> atencionPoblacionInfantil(Long encuestaID);
	
	List<InstitucionesEducativas> institucionesEducativas(Long encuestaID);
	
	List<IcoDetalleAutoevaluacion> detalleAutoevaluacion(Long encuestaID);
	
	List<Integrante> integrantes(Long encuestaID);
	
	List<ProductosVivienda> productosVivienda(Long encuestaID);

}
