package co.com.datacom.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.com.datacom.entity.AdministracionPublica;
import co.com.datacom.entity.AtencionPoblacionInfantil;
import co.com.datacom.entity.CalidadDeVida;
import co.com.datacom.entity.CoberturaEnServicios;
import co.com.datacom.entity.Ecosistema;
import co.com.datacom.entity.Educacion;
import co.com.datacom.entity.Encuesta;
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
import co.com.datacom.repository.IAdministracionPublicaRepository;
import co.com.datacom.repository.IAtencionPoblacionInfantilRepository;
import co.com.datacom.repository.IEcosistemaRepository;
import co.com.datacom.repository.IEncuestaRepository;
import co.com.datacom.repository.IFinanzaRepository;
import co.com.datacom.repository.IIcoDetalleAutoevaluacionRepository;
import co.com.datacom.repository.IInfraestructuraPublicaRepository;
import co.com.datacom.repository.IInfraestructuraSaludRepository;
import co.com.datacom.repository.IIntegranteRepository;
import co.com.datacom.repository.IMedioDeComunicacionRepository;
import co.com.datacom.repository.IOrganizacionRepository;
import co.com.datacom.repository.IPoliticasPublicasRepository;
import co.com.datacom.repository.IProductosRepository;
import co.com.datacom.repository.IProductosViviendaRepository;
import co.com.datacom.repository.IViasAccesoRepository;
import co.com.datacom.repository.InstitucionesEducativasRepository;
import co.com.datacom.service.IFichaMunicipioService;


@Service
public class FichaMunicipioServiceImpl implements IFichaMunicipioService {
			
	@Autowired
    private IAdministracionPublicaRepository iAdministracionPublicaRepository;
	
	@Autowired
	private IEncuestaRepository iEncuestaRepository;
	
	@Autowired
	private IPoliticasPublicasRepository iPoliticasPublicasRepository;
	
	@Autowired
	private IOrganizacionRepository iOrganizacionRepository;
	
	@Autowired
	private IInfraestructuraPublicaRepository iInfraestructuraPublicaRepository;
	
	@Autowired
	private IFinanzaRepository iFinanzaRepository;
	
	@Autowired
	private IMedioDeComunicacionRepository iMedioDeComunicacionRepository;
	
	@Autowired
	private IProductosRepository iProductosRepository;
	
	@Autowired
	private IViasAccesoRepository iViasAccesoRepository;
	
	@Autowired
	private IEcosistemaRepository iEcosistemaRepository;
	
	@Autowired
	private IInfraestructuraSaludRepository iInfraestructuraSaludRepository;
	
	@Autowired
	private IAtencionPoblacionInfantilRepository iAtencionPoblacionInfantilRepository;
	
	@Autowired
	private InstitucionesEducativasRepository iInstitucionesEducativasRepository;
	
	@Autowired
	private IIcoDetalleAutoevaluacionRepository iIcoDetalleAutoevaluacionRepository;
	
	@Autowired
	private IIntegranteRepository iIntegranteRepository;
	
	@Autowired
	private IProductosViviendaRepository iProductosViviendaRepository;

	@Override
	public InformacionGeneral informacionGeneral(Long encuestaID) {
		 Optional<Encuesta> oEncuesta = iEncuestaRepository.findById(encuestaID);
		 if(oEncuesta.isPresent()) {
			 return oEncuesta.get().getInformacionGeneral();
		 }
		return null;
	}

	@Override
	public PoblacionPorRangoDeEdad poblacion(Long encuestaID) {
		Optional<Encuesta> oEncuesta = iEncuestaRepository.findById(encuestaID);
		 if(oEncuesta.isPresent()) {
			 return oEncuesta.get().getPoblacionPorRangoDeEdads();
		 }
		return null;
	}

	@Override
	public CalidadDeVida calidadDeVida(Long encuestaID) {
		Optional<Encuesta> oEncuesta = iEncuestaRepository.findById(encuestaID);
		 if(oEncuesta.isPresent()) {
			 return oEncuesta.get().getCalidadVida();
		 }
		return null;
	}

	@Override
	public Vivienda viviendas(Long encuestaID) {
		Optional<Encuesta> oEncuesta = iEncuestaRepository.findById(encuestaID);
		 if(oEncuesta.isPresent()) {
			 return oEncuesta.get().getVivienda();
		 }
		return null;
	}

	@Override
	public Educacion educacion(Long encuestaID) {
		Optional<Encuesta> oEncuesta = iEncuestaRepository.findById(encuestaID);
		 if(oEncuesta.isPresent()) {
			 return oEncuesta.get().getEducacion();
		 }
		return null;
	}

	@Override
	public CoberturaEnServicios coberturaServicios(Long encuestaID) {
		Optional<Encuesta> oEncuesta = iEncuestaRepository.findById(encuestaID);
		 if(oEncuesta.isPresent()) {
			 return oEncuesta.get().getCoberturaEnServicios();
		 }
		return null;
	}

	@Override
	public List<AdministracionPublica> secretarias(Long municipioID) {
		return iAdministracionPublicaRepository.findByMunicipioId(municipioID);
	}

	@Override
	public List<PoliticasPublicas> politicas(Long municipioID) {
		return iPoliticasPublicasRepository.findByEncuestaId(municipioID);
	}

	@Override
	public List<Organizaciones> organizaciones(Long municipioID) {
		return iOrganizacionRepository.findByEncuestaId(municipioID);
	}

	@Override
	public List<InfraestructuraPublica> infraestructura(Long municipioID) {
		return iInfraestructuraPublicaRepository.findByEncuestaId(municipioID);
	}

	@Override
	public List<Finanza> finanzas(Long municipioID) {
		return iFinanzaRepository.findByEncuestaId(municipioID);
	}

	@Override
	public List<MediosDeComunicacion> mediosDeComunicacion(Long municipioID) {
		return iMedioDeComunicacionRepository.findByMunicipioId(municipioID);
	}

	@Override
	public Seguridad seguridad(Long encuestaID) {
		Optional<Encuesta> oEncuesta = iEncuestaRepository.findById(encuestaID);
		 if(oEncuesta.isPresent()) {
			 return oEncuesta.get().getSeguridad();
		 }
		return null;
	}

	@Override
	public IndicadoresDeGestion indicador(Long encuestaID) {
		Optional<Encuesta> oEncuesta = iEncuestaRepository.findById(encuestaID);
		 if(oEncuesta.isPresent()) {
			 return oEncuesta.get().getIndicadores();
		 }
		return null;
	}

	@Override
	public Territorio territorio(Long encuestaID) {
		Optional<Encuesta> oEncuesta = iEncuestaRepository.findById(encuestaID);
		 if(oEncuesta.isPresent()) {
			 return oEncuesta.get().getTerritorio();
		 }
		return null;
	}

	@Override
	public List<Producto> productos(Long municipioID) {
		return iProductosRepository.findByEncuestaId(municipioID);
	}

	@Override
	public List<ViasAcceso> vias(Long municipioID) {
		return iViasAccesoRepository.findByEncuestaId(municipioID);
	}

	@Override
	public List<Ecosistema> ecosistemas(Long encuestaID) {
		return iEcosistemaRepository.findByEncuestaId(encuestaID);
	}

	@Override
	public List<InfraestructuraSalud> infraestructuraSalud(Long encuestaID) {
		return iInfraestructuraSaludRepository.findByEncuestaId(encuestaID);
	}

	@Override
	public List<AtencionPoblacionInfantil> atencionPoblacionInfantil(Long encuestaID) {
		return iAtencionPoblacionInfantilRepository.findByEncuestaId(encuestaID);
	}

	@Override
	public List<InstitucionesEducativas> institucionesEducativas(Long encuestaID) {
		return iInstitucionesEducativasRepository.findByEncuestaId(encuestaID);
	}

	@Override
	public List<IcoDetalleAutoevaluacion> detalleAutoevaluacion(Long encuestaID) {
		return iIcoDetalleAutoevaluacionRepository.findByEncuestaId(encuestaID);
	}

	@Override
	public InformacionVivienda infoVivienda(Long encuestaID) {
		Optional<Encuesta> oEncuesta = iEncuestaRepository.findById(encuestaID);
		 if(oEncuesta.isPresent()) {
			 return oEncuesta.get().getInfoVivienda();
		 }
		return null;
	}

	@Override
	public List<Integrante> integrantes(Long encuestaID) {
		return iIntegranteRepository.findByEncuestaId(encuestaID);
	}

	@Override
	public List<ProductosVivienda> productosVivienda(Long encuestaID) {
		return iProductosViviendaRepository.findByEncuestaId(encuestaID);
	}

}
