package co.com.datacom.service.impl;

import java.io.File;
import java.io.FileOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.util.CellRangeAddress;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import co.com.datacom.entity.AdministracionPublica;
import co.com.datacom.entity.Encuesta;
import co.com.datacom.entity.Finanza;
import co.com.datacom.entity.IcoDetalleAutoevaluacion;
import co.com.datacom.entity.IcoPlanTrabajo;
import co.com.datacom.entity.IcoPlanTrabajoDetalle;
import co.com.datacom.entity.InfraestructuraPublica;
import co.com.datacom.entity.MediosDeComunicacion;
import co.com.datacom.entity.Organizaciones;
import co.com.datacom.entity.PoliticasPublicas;
import co.com.datacom.entity.Producto;
import co.com.datacom.repository.IEncuestaRepository;
import co.com.datacom.repository.IIcoPlanTrabajoRepository;
import co.com.datacom.service.IReporteService;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class ReporteServiceImpl implements IReporteService {
	
	@Autowired
	private IEncuestaRepository repository;
	
	@Autowired
	private IIcoPlanTrabajoRepository planRepository;
	
	@Value("${datacom.path-files}")
	private String pathFile;
	
	private final static String DIRECTORIO_UPLOAD = "/reportes";
	
	private HSSFWorkbook libro;
	
	@Override
	public byte[] planTrabajoIco(Long icoID) {
		
		log.info("Service ReporteServiceImpl, Ingresa al método fichaIco");
		
		IcoPlanTrabajo plan = planRepository.findById(icoID).get();
		
		String nombreArchivo = plan.getTitulo()+".xls";
		
		log.info("Nombre Archivo: " + nombreArchivo);
		
		Path rutaArchivo = getPath(nombreArchivo);
		
		log.info("Path Archivo: " + rutaArchivo.toString());
		
        libro = new HSSFWorkbook();
        
        CellStyle headerStyle = libro.createCellStyle();
		Font font = libro.createFont();
		font.setBold(true);
		headerStyle.setFont(font);
		

        HSSFSheet hoja = libro.createSheet("Plan Trabajo");
        
        log.info("Se crea la hoja Plan Trabajo: ");

        HSSFRow tituloPlanTrabajo = hoja.createRow(0);
        
        tituloPlanTrabajo.createCell(0).setCellValue(plan.getTitulo());
        
        hoja.addMergedRegion(new CellRangeAddress(0, 0, 0, 6));
        
        List<IcoPlanTrabajoDetalle> detalleList = plan.getDetalle();
        
        HSSFRow encabezadoPlan = hoja.createRow(1);        
        
        encabezadoPlan.createCell(0).setCellValue("Tema");
        encabezadoPlan.createCell(1).setCellValue("Indicador");
        encabezadoPlan.createCell(2).setCellValue("Calificación");
        encabezadoPlan.createCell(3).setCellValue("Actividad");
        encabezadoPlan.createCell(4).setCellValue("Responsable");
        encabezadoPlan.createCell(5).setCellValue("Cargo");
        encabezadoPlan.createCell(6).setCellValue("Plazo");
        
        for (int i = 0; i < detalleList.size(); ++i) {
        	IcoPlanTrabajoDetalle detalle = detalleList.get(i);
        	if(detalle.getId() > 0) {
        		HSSFRow datosDetalle = hoja.createRow(i + 2);
        		datosDetalle.createCell(0).setCellValue(detalle.getIndicador().getTema().getDescripcion());
        		datosDetalle.createCell(1).setCellValue(detalle.getIndicador().getDescripcion());
        		datosDetalle.createCell(2).setCellValue(detalle.getCalificacion());
        		datosDetalle.createCell(3).setCellValue(detalle.getActividad());
        		datosDetalle.createCell(4).setCellValue(detalle.getResponsable());
        		datosDetalle.createCell(5).setCellValue(detalle.getCargo() != null ? detalle.getCargo().getNombre() : "");
        		datosDetalle.createCell(6).setCellValue(detalle.getFecha_vencimiento());
        	}
        }
        
        
        
        try {        	
        	log.info("Entra al try para guardar el libro: ");
        	File file;
			file = rutaArchivo.toFile();
            FileOutputStream elFichero = new FileOutputStream(rutaArchivo.toFile());
            libro.write(elFichero);
            elFichero.close();
            return Files.readAllBytes(file.toPath());
        } catch (Exception e) {
        	log.error("Error en el servicio: " + e.getMessage());
            e.printStackTrace();
        }
		
		return null;
		
	}
	
	@Override
	public byte[] fichaIco(Long encuestaID) {
		
		log.info("Service ReporteServiceImpl, Ingresa al método fichaIco");
		
		Encuesta encuesta = repository.findById(encuestaID).get();
		
		String nombreArchivo = (encuesta.getDescripcion() != null ) ? encuesta.getDescripcion()+".xls" : "Ico.xls";
		
		log.info("Nombre Archivo: " + nombreArchivo);
		
		Path rutaArchivo = getPath(nombreArchivo);
		
		log.info("Path Archivo: " + rutaArchivo.toString());
		
        libro = new HSSFWorkbook();

        HSSFSheet hoja = libro.createSheet("Evaluación Ico");
        
        log.info("Se crea la hoja Información General: ");

        HSSFRow nombreJac = hoja.createRow(0);
        
        if(encuesta.getInformacionGeneral() != null && encuesta.getInformacionGeneral().getJac() != null) {
        	nombreJac.createCell(0).setCellValue(encuesta.getInformacionGeneral().getJac().getNoRut() + " - " + encuesta.getInformacionGeneral().getJac().getNombre());
        }
        
//        List<IcoDetalleAutoevaluacion> detalleAutoevaluacion = encuesta.getDetalleAutoevaluacion();
        
//        HSSFRow encabezadoEvaluacion = hoja.createRow(1);
//        
//        encabezadoEvaluacion.createCell(0).setCellValue("Área");
//        encabezadoEvaluacion.createCell(1).setCellValue("Subárea");
//        encabezadoEvaluacion.createCell(2).setCellValue("Tema");
//        encabezadoEvaluacion.createCell(3).setCellValue("Indicador");
//        encabezadoEvaluacion.createCell(4).setCellValue("Calificación");
        
//        for (int i = 0; i < detalleAutoevaluacion.size(); ++i) {
//        	IcoDetalleAutoevaluacion detalle = detalleAutoevaluacion.get(i);
//        	if(detalle.getId() > 0) {
//        		HSSFRow datosDetalle = hoja.createRow(i + 2);
//        		datosDetalle.createCell(0).setCellValue(detalle.getIndicador().getTema().getSubarea().getArea().getDescripcion());
//        		datosDetalle.createCell(1).setCellValue(detalle.getIndicador().getTema().getSubarea().getDescripcion());
//        		datosDetalle.createCell(2).setCellValue(detalle.getIndicador().getTema().getDescripcion());
//        		datosDetalle.createCell(3).setCellValue(detalle.getIndicador().getDescripcion());
//        		datosDetalle.createCell(4).setCellValue(detalle.getCalificacion());
//        	}
//        }
        
//        HSSFRow totalPromedioEvaluacion = hoja.createRow(33);
//        HSSFRow totalEvaluacion = hoja.getRow(33);
//        totalPromedioEvaluacion.createCell(3).setCellValue("CALIFICACIÓN");
//        totalPromedioEvaluacion.createCell(4).setCellValue(0);
//        HSSFCell total = totalEvaluacion.getCell(4);
//		total.setCellFormula(String.format("AVERAGE(E3:E%d)", 2 + detalleAutoevaluacion.size()));
        
        try {
        	
        	log.info("Entra al try para guardar el libro: ");
        	File file;
			file = rutaArchivo.toFile();
            FileOutputStream elFichero = new FileOutputStream(rutaArchivo.toFile());
            libro.write(elFichero);
            elFichero.close();
            return Files.readAllBytes(file.toPath());
        } catch (Exception e) {
        	log.error("Error en el servicio: " + e.getMessage());
            e.printStackTrace();
        }
        
        return null;       
		
	}
	
	

	@Override
	public byte[] fichaMunicipal(Long encuestaID) {
		
		log.info("Service ReporteServiceImpl, Ingresa al método fichaMunicipal");
		
		Encuesta encuesta = repository.findById(encuestaID).get();
		
		String nombreArchivo = encuesta.getDescripcion()+".xls";
		
		log.info("Nombre Archivo: " + nombreArchivo);
		
		Path rutaArchivo = getPath(nombreArchivo);
		
		log.info("Path Archivo: " + rutaArchivo.toString());
		
		// Se crea el libro
        libro = new HSSFWorkbook();

        // Se crea la hoja de información general
        HSSFSheet hoja = libro.createSheet("InformacionGeneral");
        
        log.info("Se crea la hoja Información General: ");

        // Se crea una fila dentro de la hoja
        HSSFRow encabezado = hoja.createRow(0);
        
        HSSFRow datos = hoja.createRow(1);
        
        encabezado.createCell(0).setCellValue("Item");
        datos.createCell(0).setCellValue(encuesta.getId());
        
        encabezado.createCell(1).setCellValue("Tipo Encuesta");
        datos.createCell(1).setCellValue(encuesta.getTipoEncuesta().getTitle());
        
        encabezado.createCell(2).setCellValue("Tipo de Estudio");
        datos.createCell(2).setCellValue(encuesta.getTipoEstudio().getNombre());
        
        encabezado.createCell(3).setCellValue("Descripción");
        datos.createCell(3).setCellValue(encuesta.getDescripcion());
        
        encabezado.createCell(4).setCellValue("Fecha");
        datos.createCell(4).setCellValue(encuesta.getAnio()+"-"+encuesta.getMes()+"-"+encuesta.getDia());
        
        if(encuesta.getInformacionGeneral() != null ) {
        	
        	log.info("Linea 88. Información general es diferente de null");
        
        encabezado.createCell(5).setCellValue("Departamento");
        datos.createCell(5).setCellValue(encuesta.getInformacionGeneral().getMunicipio().getDepartamento().getNombreDepartamento());
        
        encabezado.createCell(6).setCellValue("Municipio");
        datos.createCell(6).setCellValue(encuesta.getInformacionGeneral().getMunicipio().getNombreMunicipio());
        
        encabezado.createCell(7).setCellValue("Región");
        datos.createCell(7).setCellValue(encuesta.getInformacionGeneral().getRegion());
        
        encabezado.createCell(8).setCellValue("Extensión");
        datos.createCell(8).setCellValue(encuesta.getInformacionGeneral().getExtension());
        
        encabezado.createCell(9).setCellValue("Límite norte");
        datos.createCell(9).setCellValue(encuesta.getInformacionGeneral().getLimiteNorte());
        
        encabezado.createCell(10).setCellValue("Límite sur");
        datos.createCell(10).setCellValue(encuesta.getInformacionGeneral().getLimiteSur());
        
        encabezado.createCell(11).setCellValue("Límite oriente");
        datos.createCell(11).setCellValue(encuesta.getInformacionGeneral().getLimiteOriente());
        
        encabezado.createCell(12).setCellValue("Límite occidente");
        datos.createCell(12).setCellValue(encuesta.getInformacionGeneral().getLimiteOccidente());
        
        encabezado.createCell(13).setCellValue("Composición");
        datos.createCell(13).setCellValue(encuesta.getInformacionGeneral().getComposicion());
        
        encabezado.createCell(14).setCellValue("Gentilicio");
        datos.createCell(14).setCellValue(encuesta.getInformacionGeneral().getGentilicio());
        
        encabezado.createCell(15).setCellValue("Altitud");
        datos.createCell(15).setCellValue(encuesta.getInformacionGeneral().getAltitud());
        
        encabezado.createCell(16).setCellValue("Fecha de fundación");
        datos.createCell(16).setCellValue(encuesta.getInformacionGeneral().getFechaFundacion());
        
        encabezado.createCell(17).setCellValue("Categoria");
        datos.createCell(17).setCellValue(encuesta.getIndicadores() != null ? encuesta.getIndicadores().getCategoria(): "No registra");
        //datos.createCell(17).setCellValue("No registra");
        
        encabezado.createCell(18).setCellValue("Emblema");
        datos.createCell(18).setCellValue(encuesta.getInformacionGeneral().getEmblema());
        
        encabezado.createCell(19).setCellValue("Personaje");
        datos.createCell(19).setCellValue(encuesta.getInformacionGeneral().getPersonajeRepresentativo());
        
        /**Demografía*/
        
        encabezado.createCell(20).setCellValue("Población Urbana");
        datos.createCell(20).setCellValue(encuesta.getInformacionGeneral().getPoblacionUrbana()); 
        
        encabezado.createCell(21).setCellValue("Población Rural");
        datos.createCell(21).setCellValue(encuesta.getInformacionGeneral().getPoblacionRural()); 
        
        encabezado.createCell(22).setCellValue("Población Hombres");
        datos.createCell(22).setCellValue(encuesta.getInformacionGeneral().getNoHombres()); 
        
        encabezado.createCell(23).setCellValue("Población Mujeres");
        datos.createCell(23).setCellValue(encuesta.getInformacionGeneral().getNoMujeres());
        
        encabezado.createCell(24).setCellValue("Población Indígena");
        datos.createCell(24).setCellValue(encuesta.getInformacionGeneral().getNoIndigenas());
        
        encabezado.createCell(25).setCellValue("Población Afro");
        datos.createCell(25).setCellValue(encuesta.getInformacionGeneral().getNoAfro());
        
        encabezado.createCell(26).setCellValue("Tasa de Fecundidad");
        datos.createCell(26).setCellValue(encuesta.getInformacionGeneral().getTasaFecundidad());
        
        encabezado.createCell(27).setCellValue("Tasa de Natalidad");
        datos.createCell(27).setCellValue(encuesta.getInformacionGeneral().getTasaNatalidad());
        
        encabezado.createCell(28).setCellValue("Densidad Poblacional");
        datos.createCell(28).setCellValue(encuesta.getInformacionGeneral().getDensidad());
        }
        
        /**Composición etaria*/
        
        if(encuesta.getPoblacionPorRangoDeEdads() != null) {
        	
        	log.info("Linea 169. Poblacion por rangos de edad es diferente de null");
        
        encabezado.createCell(29).setCellValue("Año de medición Población");
        datos.createCell(29).setCellValue(encuesta.getPoblacionPorRangoDeEdads().getAno());
        
        encabezado.createCell(30).setCellValue("Población entre los 0 y 4 años");
        datos.createCell(30).setCellValue(encuesta.getPoblacionPorRangoDeEdads().getDe0A4Anos());
        
        encabezado.createCell(31).setCellValue("Población entre los 5 y 9 años");
        datos.createCell(31).setCellValue(encuesta.getPoblacionPorRangoDeEdads().getDe5A9Anos());
        
        encabezado.createCell(32).setCellValue("Población entre los 10 y 14 años");
        datos.createCell(32).setCellValue(encuesta.getPoblacionPorRangoDeEdads().getDe10A14Anos());
        
        encabezado.createCell(33).setCellValue("Población entre los 15 y 19 años");
        datos.createCell(33).setCellValue(encuesta.getPoblacionPorRangoDeEdads().getDe15A19Anos());
        
        encabezado.createCell(34).setCellValue("Población entre los 20 y 24 años");
        datos.createCell(34).setCellValue(encuesta.getPoblacionPorRangoDeEdads().getDe20A24Anos());
        
        encabezado.createCell(35).setCellValue("Población entre los 25 y 29 años");
        datos.createCell(35).setCellValue(encuesta.getPoblacionPorRangoDeEdads().getDe25A29Anos());
        
        encabezado.createCell(36).setCellValue("Población entre los 30 y 34 años");
        datos.createCell(36).setCellValue(encuesta.getPoblacionPorRangoDeEdads().getDe30A34Anos());
        
        encabezado.createCell(37).setCellValue("Población entre los 35 y 39 años");
        datos.createCell(37).setCellValue(encuesta.getPoblacionPorRangoDeEdads().getDe35A39Anos());
        
        encabezado.createCell(38).setCellValue("Población entre los 40 y 44 años");
        datos.createCell(38).setCellValue(encuesta.getPoblacionPorRangoDeEdads().getDe40A44Anos());
        
        encabezado.createCell(39).setCellValue("Población entre los 45 y 49 años");
        datos.createCell(39).setCellValue(encuesta.getPoblacionPorRangoDeEdads().getDe45A49Anos());
        
        encabezado.createCell(40).setCellValue("Población entre los 50 y 54 años");
        datos.createCell(40).setCellValue(encuesta.getPoblacionPorRangoDeEdads().getDe50A54Anos());
        
        encabezado.createCell(41).setCellValue("Población entre los 55 y 59 años");
        datos.createCell(41).setCellValue(encuesta.getPoblacionPorRangoDeEdads().getDe55A59Anos());
        
        encabezado.createCell(42).setCellValue("Población entre los 60 y 64 años");
        datos.createCell(42).setCellValue(encuesta.getPoblacionPorRangoDeEdads().getDe60A64Anos());
        
        encabezado.createCell(43).setCellValue("Población entre los 65 y 69 años");
        datos.createCell(43).setCellValue(encuesta.getPoblacionPorRangoDeEdads().getDe65A69Anos());
        
        encabezado.createCell(44).setCellValue("Población entre los 70 y 74 años");
        datos.createCell(44).setCellValue(encuesta.getPoblacionPorRangoDeEdads().getDe70A74Anos());
        
        encabezado.createCell(45).setCellValue("Población entre los 75 y 79 años");
        datos.createCell(45).setCellValue(encuesta.getPoblacionPorRangoDeEdads().getDe75A79Anos());
        
        encabezado.createCell(46).setCellValue("Población de mas de 80 años");
        datos.createCell(46).setCellValue(encuesta.getPoblacionPorRangoDeEdads().getMayorA80Anos());
	}
        
        /**Calidad de vida*/
        
        if(encuesta.getCalidadVida() != null) {
        	
        	log.info("Linea 230. Calidad de Vida es diferente de null");
        
        encabezado.createCell(47).setCellValue("Año de medición calidad de vida");
        datos.createCell(47).setCellValue(encuesta.getCalidadVida().getAno());
        
        encabezado.createCell(48).setCellValue("Índice de pobreza urbano");
        datos.createCell(48).setCellValue(encuesta.getCalidadVida().getIpmUrbana());
        
        encabezado.createCell(49).setCellValue("Índice de pobreza rural");
        datos.createCell(49).setCellValue(encuesta.getCalidadVida().getIpmRural());
        
        encabezado.createCell(50).setCellValue("Necesidades básicas insatisfecha urbano");
        datos.createCell(50).setCellValue(encuesta.getCalidadVida().getNbi_urbano());
        
        encabezado.createCell(51).setCellValue("Necesidades básicas insatisfecha rural");
        datos.createCell(51).setCellValue(encuesta.getCalidadVida().getNbi_rural());
        
        encabezado.createCell(52).setCellValue("Población condición miseria urbana");
        datos.createCell(52).setCellValue(encuesta.getCalidadVida().getPcmUrbano());
        
        encabezado.createCell(53).setCellValue("Población condición miseria rural");
        datos.createCell(53).setCellValue(encuesta.getCalidadVida().getPcmRural());
        }
        
        /**educación*/
        
        if(encuesta.getEducacion() != null ) {
        	
        	log.info("Linea 258. Educación es diferente de null");
        
        encabezado.createCell(54).setCellValue("Año medición educación");
        datos.createCell(54).setCellValue(encuesta.getEducacion().getAno());
        
        encabezado.createCell(55).setCellValue("Cobertura neta transición");
        datos.createCell(55).setCellValue(encuesta.getEducacion().getCoberturaNetaTransicion());
        
        encabezado.createCell(56).setCellValue("Cobertura neta básica primaria");
        datos.createCell(56).setCellValue(encuesta.getEducacion().getCoberturaNetaBasicaPrimaria());
        
        encabezado.createCell(57).setCellValue("Cobertura neta básica secundaria");
        datos.createCell(57).setCellValue(encuesta.getEducacion().getCoberturaNetaBasicaSecundaria());
        
        encabezado.createCell(58).setCellValue("Cobertura neta educación media");
        datos.createCell(58).setCellValue(encuesta.getEducacion().getCoberturaNetaEducacionMedia());
        
        encabezado.createCell(59).setCellValue("Cobertura neta total");
        datos.createCell(59).setCellValue(encuesta.getEducacion().getCoberturaNetaTotal());
        
        encabezado.createCell(60).setCellValue("Cobertura bruta transición");
        datos.createCell(60).setCellValue(encuesta.getEducacion().getCoberturaBrutaTransicion());
        
        encabezado.createCell(61).setCellValue("Cobertura bruta básica primaria");
        datos.createCell(61).setCellValue(encuesta.getEducacion().getCoberturaBrutaBasicaPrimaria());
        
        encabezado.createCell(62).setCellValue("Cobertura bruta básica secundaria");
        datos.createCell(62).setCellValue(encuesta.getEducacion().getCoberturaBrutaBasicaSecundaria());
        
        encabezado.createCell(63).setCellValue("Cobertura bruta educación media");
        datos.createCell(63).setCellValue(encuesta.getEducacion().getCoberturaBrutaEducacionMedia());
        
        encabezado.createCell(64).setCellValue("Cobertura bruta total");
        datos.createCell(64).setCellValue(encuesta.getEducacion().getCoberturaBrutaTotal());
        
        encabezado.createCell(65).setCellValue("Tasa analfabetismo urbano");
        datos.createCell(65).setCellValue(encuesta.getEducacion().getTasaDeAnalfabestismoUrbano());
        
        encabezado.createCell(66).setCellValue("Tasa analfabetismo rural");
        datos.createCell(66, CellType.STRING).setCellValue(encuesta.getEducacion().getTasaDeAnalfabestismoRural());
        
        encabezado.createCell(67).setCellValue("Puntaje promedio pruebas saber 11 matemáticas");
        datos.createCell(67).setCellValue(encuesta.getEducacion().getPuntajePromedioSaberMatematica());
        
        encabezado.createCell(68).setCellValue("Puntaje promedio pruebas saber 11 lectura");
        datos.createCell(68).setCellValue(encuesta.getEducacion().getPuntajePromedioSaberLectura());
        
        log.info("Linea 306. Finaliza educación");
        
        }
        
        /**Vivienda*/
        
        if(encuesta.getVivienda() != null) {
        	
        	log.info("Linea 311. Vivienda es diferente de null");
        
        encabezado.createCell(69).setCellValue("No. viviendas urbanas");
        datos.createCell(69).setCellValue(encuesta.getVivienda().getNumeroDeViviendasUrbanas());
        
        encabezado.createCell(70).setCellValue("No. viviendas rurales");
        datos.createCell(70).setCellValue(encuesta.getVivienda().getNumeroDeViviendasRurales() != null ? encuesta.getVivienda().getNumeroDeViviendasRurales() : 0);
        
        encabezado.createCell(71).setCellValue("No. hogares urbanos");
        datos.createCell(71).setCellValue(encuesta.getVivienda().getNumeroDeHogaresUrbanos());
        
        encabezado.createCell(72).setCellValue("No. hogares rurales");
        datos.createCell(72).setCellValue(encuesta.getVivienda().getNumeroDeHogaresRurales());
        
        encabezado.createCell(69).setCellValue("Déficit cuantitativo");
        datos.createCell(69).setCellValue(encuesta.getVivienda().getDeficitCuantitativo());
        
        encabezado.createCell(70).setCellValue("Déficit cualitativo");
        datos.createCell(70).setCellValue(encuesta.getVivienda().getDeficitCualitativo());
	}
        
        /**Servicios*/
        
        if(encuesta.getCoberturaEnServicios() != null ) {
        	
        	log.info("Linea 336. Cobertura servicios es diferente de null");
        
        encabezado.createCell(71).setCellValue("Año medición servicios públicos");
        datos.createCell(71).setCellValue(encuesta.getCoberturaEnServicios().getAno());
        
        encabezado.createCell(72).setCellValue("Cobertura energía eléctrica urbana");
        datos.createCell(72).setCellValue(encuesta.getCoberturaEnServicios().getEnergiaElectricaUrbana());
        
        encabezado.createCell(73).setCellValue("Cobertura energía eléctrica rural");
        datos.createCell(73).setCellValue(encuesta.getCoberturaEnServicios().getEnergiaElectricaRural());
        
        encabezado.createCell(74).setCellValue("Cobertura acueducto urbano");
        datos.createCell(74).setCellValue(encuesta.getCoberturaEnServicios().getAcueductoUrbano());
        
        encabezado.createCell(75).setCellValue("Cobertura acueducto rural");
        datos.createCell(75).setCellValue(encuesta.getCoberturaEnServicios().getAcueductoRural());
        
        encabezado.createCell(76).setCellValue("Cobertura alcantarillado urbano");
        datos.createCell(76).setCellValue(encuesta.getCoberturaEnServicios().getAlcantarilladoUrbana());
        
        encabezado.createCell(77).setCellValue("Cobertura alcantarillado rural");
        datos.createCell(77).setCellValue(encuesta.getCoberturaEnServicios().getAlcantarilladoRural());
        
        encabezado.createCell(78).setCellValue("Cobertura gas natural urbano");
        datos.createCell(78).setCellValue(encuesta.getCoberturaEnServicios().getGasNaturalUrbana());
        
        encabezado.createCell(79).setCellValue("Cobertura gas natural rural");
        datos.createCell(79).setCellValue(encuesta.getCoberturaEnServicios().getGasNaturalRural());
        
        encabezado.createCell(78).setCellValue("Cobertura internet urbano");
        datos.createCell(78).setCellValue(encuesta.getCoberturaEnServicios().getInternetUrbana());
        
        encabezado.createCell(79).setCellValue("Cobertura internet rural");
        datos.createCell(79).setCellValue(encuesta.getCoberturaEnServicios().getInternetRural());
	}
        
        /**Seguridad*/
        
        if(encuesta.getSeguridad() != null) {
        	
        	log.info("Linea 376. Seguridad es diferente de null");
        
	        encabezado.createCell(80).setCellValue("Homicidios año");
	        datos.createCell(80).setCellValue(encuesta.getSeguridad().getAno());
	        
	        encabezado.createCell(81).setCellValue("Tasa de Homicidios");
	        datos.createCell(81).setCellValue(encuesta.getSeguridad().getTasaHomicidios());
	        
	        encabezado.createCell(82).setCellValue("Población víctima");
	        datos.createCell(82).setCellValue(encuesta.getSeguridad().getPoblacionVictimaDelConflicto());
	        
	        encabezado.createCell(83).setCellValue("Otros delitos");
	        datos.createCell(83).setCellValue(encuesta.getSeguridad().getOtrosDelitos());
        
        }
        
        /**Administración publica*/
        
        if(encuesta.getInformacionGeneral() != null) {
        	
        	log.info("Linea 396. Información general es diferente de null");
        
	        encabezado.createCell(84).setCellValue("Dirección Alcaldia");
	        datos.createCell(84).setCellValue(encuesta.getInformacionGeneral().getDireccionAlcaldia());
	        
	        encabezado.createCell(85).setCellValue("Teléfono Alcaldia");
	        datos.createCell(85).setCellValue(encuesta.getInformacionGeneral().getTelefono());
	        
	        encabezado.createCell(86).setCellValue("Horario de atención Alcaldia");
	        datos.createCell(86).setCellValue(encuesta.getInformacionGeneral().getHorarioDeAtencion());
	        
	        encabezado.createCell(87).setCellValue("Correo Alcaldia");
	        datos.createCell(87).setCellValue(encuesta.getInformacionGeneral().getCorreo());
	        
	        encabezado.createCell(88).setCellValue("Página web Alcaldia");
	        datos.createCell(88).setCellValue(encuesta.getInformacionGeneral().getPaginaWeb());
	        
	        encabezado.createCell(89).setCellValue("Página facebook Alcaldia");
	        datos.createCell(89).setCellValue(encuesta.getInformacionGeneral().getPaginaDeFacebook());
	        
	        encabezado.createCell(90).setCellValue("Alcalde");
	        datos.createCell(90).setCellValue(encuesta.getInformacionGeneral().getAlcalde());
	        
	        encabezado.createCell(91).setCellValue("Partido Político Alcalde");
	        datos.createCell(91).setCellValue(encuesta.getInformacionGeneral().getPartidoPolitico());
	        
	        encabezado.createCell(92).setCellValue("Teléfono Alcalde");
	        datos.createCell(92).setCellValue(encuesta.getInformacionGeneral().getTelefonoAlcalde());
	        
	        encabezado.createCell(93).setCellValue("Correo Alcalde");
	        datos.createCell(93).setCellValue(encuesta.getInformacionGeneral().getCorreoAlcalde());
	        
	        encabezado.createCell(94).setCellValue("No. funcionarios alcaldia");
	        datos.createCell(94).setCellValue(encuesta.getInformacionGeneral().getNumeroFuncionarios());
        }
        
        /**Indicadores de gestión*/
        
        if(encuesta.getIndicadores() != null) {  
        	
        	log.info("Linea 436. Indicadores es diferente de null");
        	
	        encabezado.createCell(95).setCellValue("Índice de desempeño fiscal");
	        datos.createCell(95).setCellValue(encuesta.getIndicadores().getIndiceDeDesempenoFiscal());
	        
	        encabezado.createCell(96).setCellValue("Nivel");
	        datos.createCell(96).setCellValue(encuesta.getIndicadores().getNivelDeDesempeno());
	        
	        encabezado.createCell(97).setCellValue("Índice de funcionamiento");
	        datos.createCell(97).setCellValue(encuesta.getIndicadores().getIndiceDeFuncionamiento());
	        
	        encabezado.createCell(98).setCellValue("Cumple límite de ley 617 de 2000");
	        datos.createCell(98).setCellValue(encuesta.getIndicadores().getCumpleLimiteDeley() ? "SI" : "NO");
	        
	        encabezado.createCell(99).setCellValue("Dependencia transferencia");
	        datos.createCell(99).setCellValue(encuesta.getIndicadores().getDependenciaDetransferencia());
	        
	        encabezado.createCell(100).setCellValue("Índice de gestión y transparencia");
	        datos.createCell(100).setCellValue(encuesta.getIndicadores().getIndiceDeGestionYTransferencia());
	        
	        encabezado.createCell(101).setCellValue("Índice de resultado");
	        datos.createCell(101).setCellValue(encuesta.getIndicadores().getIndiceDeResultado());
	        
	        encabezado.createCell(102).setCellValue("medidor de desempeño municipal");
	        datos.createCell(102).setCellValue(encuesta.getIndicadores().getMedidorDesempenoMunicipal());
	        
	        encabezado.createCell(103).setCellValue("Nivel");
	        datos.createCell(103).setCellValue(encuesta.getIndicadores().getNivelDesempenoMunicipal());
        }
        
        /**Territorio*/
        
        if(encuesta.getTerritorio() != null) {   
        	
        	log.info("Linea 470. Territorio es diferente de null");
        	
	        encabezado.createCell(104).setCellValue("Cuenta con plan de ordenamiento territorial");
	        datos.createCell(104).setCellValue(encuesta.getTerritorio().getPlanDeOrdenamiento() ? "SI" : "NO");
	        
	        encabezado.createCell(105).setCellValue("Archivo");
	        datos.createCell(105).setCellValue(encuesta.getTerritorio().getPlanDeOrdenamientoFile() != null ? 
	        		encuesta.getTerritorio().getPlanDeOrdenamientoFile().getNombreOriginal() : "");
	        
	        encabezado.createCell(106).setCellValue("Cuenta con plan de gestión ambiental");
	        datos.createCell(106).setCellValue(encuesta.getTerritorio().getPlanDeGestionAmbiental() ? "SI" : "NO");
	        
	        encabezado.createCell(107).setCellValue("Archivo");
	        datos.createCell(107).setCellValue(encuesta.getTerritorio().getPlanDeGestionAmbientalFile() != null ? 
	        		encuesta.getTerritorio().getPlanDeGestionAmbientalFile().getNombreOriginal() : "");
	        
	        encabezado.createCell(108).setCellValue("Cuenta con delimitación de áreas protegidas");
	        datos.createCell(108).setCellValue(encuesta.getTerritorio().getDelimitacionDeAreasProtegidas() ? "SI" : "NO");
	        
	        encabezado.createCell(109).setCellValue("Archivo");
	        datos.createCell(109).setCellValue(encuesta.getTerritorio().getDelimitacionDeAreasProtegidasFile() != null ? 
	        		encuesta.getTerritorio().getDelimitacionDeAreasProtegidasFile().getNombreOriginal() : "");
	        
	        encabezado.createCell(110).setCellValue("Cuenta con plan de ordenamiento de cuencas hidrográficas");
	        datos.createCell(110).setCellValue(encuesta.getTerritorio().getPlanDeOrdenamientoDeCuentasHidricas() ? "SI" : "NO");
	        
	        encabezado.createCell(111).setCellValue("Archivo");
	        datos.createCell(111).setCellValue(encuesta.getTerritorio().getPlanDeOrdenamientoDeCuentasHidricasFile() != null ? 
	        		encuesta.getTerritorio().getPlanDeOrdenamientoDeCuentasHidricasFile().getNombreOriginal() : "");
	        
	        encabezado.createCell(112).setCellValue("Cuenta con zonas forestales protectoras");
	        datos.createCell(112).setCellValue(encuesta.getTerritorio().getZonasForestalesProtectoras() ? "SI" : "NO");
	        
	        encabezado.createCell(113).setCellValue("Archivo");
	        datos.createCell(113).setCellValue(encuesta.getTerritorio().getZonasForestalesProtectorasFile() != null ? 
	        		encuesta.getTerritorio().getZonasForestalesProtectorasFile().getNombreOriginal() : "");
	        
	        encabezado.createCell(114).setCellValue("Está el municipio en zona de parques nacionales naturales");
	        datos.createCell(114).setCellValue(encuesta.getTerritorio().getEnZonaDeParquesNaturales() ? "SI" : "NO");
	        
	        encabezado.createCell(115).setCellValue("Archivo");
	        datos.createCell(115).setCellValue(encuesta.getTerritorio().getNombreParque());
	        
	        encabezado.createCell(116).setCellValue("Cuenta con catastro actualizado");
	        datos.createCell(116).setCellValue(encuesta.getTerritorio().getCatastroActualizado() ? "SI" : "NO");
	        
	        encabezado.createCell(117).setCellValue("Archivo");
	        datos.createCell(117).setCellValue(encuesta.getTerritorio().getCatastroActualizadoFile() != null ? 
	        		encuesta.getTerritorio().getCatastroActualizadoFile().getNombreOriginal() : "");
        
        }
        
        /**Territorio*/
        
        if(encuesta.getInformacionGeneral() != null) {
        	
        	log.info("Linea 526. Información general es diferente de null");
        	
        	encabezado.createCell(118).setCellValue("% participación elecciones locales");
	        datos.createCell(118).setCellValue(encuesta.getInformacionGeneral().getPorcentajeElecciones());
	        
	        encabezado.createCell(119).setCellValue("Total votos del alcalde");
	        datos.createCell(119).setCellValue(encuesta.getInformacionGeneral().getTotalVotosAlcalde());
	        
	        encabezado.createCell(120).setCellValue("% votos");
	        datos.createCell(120).setCellValue(encuesta.getInformacionGeneral().getPorcentajeVotos());
	        
	        encabezado.createCell(121).setCellValue("Producto artesanal característico");
	        datos.createCell(121).setCellValue(encuesta.getInformacionGeneral().getProductoArtesanal());
	        
	        encabezado.createCell(122).setCellValue("Riqueza natural");
	        datos.createCell(122).setCellValue(encuesta.getInformacionGeneral().getRiquesaNatural());
	        
	        encabezado.createCell(123).setCellValue("Bien o expresión cultural");
	        datos.createCell(123).setCellValue(encuesta.getInformacionGeneral().getExpresionCultural());
	        
	        encabezado.createCell(124).setCellValue("Expresión artística");
	        datos.createCell(124).setCellValue(encuesta.getInformacionGeneral().getExpresionArtistica());
        	
        }
        
     // Se crea la hoja para las secretarias
        HSSFSheet secretariasSheet = libro.createSheet("Secretarias");

        // Se crea una fila dentro de la hoja
        HSSFRow encabezadoSecretarias = secretariasSheet.createRow(0);
        
        log.info("Se crea la hoja Secretarias: ");
        
        
        
        encabezadoSecretarias.createCell(0).setCellValue("Item");
        encabezadoSecretarias.createCell(1).setCellValue("Secretaria");
        encabezadoSecretarias.createCell(2).setCellValue("Teléfono");
        encabezadoSecretarias.createCell(3).setCellValue("Email");
        encabezadoSecretarias.createCell(4).setCellValue("Encuesta");
        
        List<AdministracionPublica> secretarias = encuesta.getAdministracionPublica();
        
        for (int i = 0; i < secretarias.size(); ++i) {
        	AdministracionPublica secretaria = secretarias.get(i);
        	if(secretaria.getId() > 0) {
        		HSSFRow datosSecretarias = secretariasSheet.createRow(i + 1);
        		datosSecretarias.createCell(0).setCellValue(secretaria.getId());
        		datosSecretarias.createCell(1).setCellValue(secretaria.getIdGabinete().getNombre());
        		datosSecretarias.createCell(2).setCellValue(secretaria.getTelefono());
        		datosSecretarias.createCell(3).setCellValue(secretaria.getCorreo());
        		datosSecretarias.createCell(4).setCellValue(secretaria.getEncuesta().getId());
        	}
        }
        
     // Se crea la hoja para las politicas publicas
        HSSFSheet politicasSheet = libro.createSheet("PoliticasPublicas");

        // Se crea una fila dentro de la hoja
        HSSFRow encabezadoPoliticas = politicasSheet.createRow(0);
        
        log.info("Se crea la hoja Políticas Publicas: ");
        
        encabezadoPoliticas.createCell(0).setCellValue("Item");
        encabezadoPoliticas.createCell(1).setCellValue("Política");
        encabezadoPoliticas.createCell(2).setCellValue("No. Acuerdo");
        encabezadoPoliticas.createCell(3).setCellValue("Año");
        encabezadoPoliticas.createCell(4).setCellValue("Encuesta");
        
        List<PoliticasPublicas> politicas = encuesta.getPoliticas();
        
        for (int i = 0; i < politicas.size(); ++i) {
        	PoliticasPublicas politica = politicas.get(i);
        	if(politica.getId() > 0) {
        		HSSFRow datosPolitica = politicasSheet.createRow(i + 1);
        		datosPolitica.createCell(0).setCellValue(politica.getId());
        		datosPolitica.createCell(1).setCellValue(politica.getTipoPolitica().getNombre());
        		datosPolitica.createCell(2).setCellValue(politica.getNumero());
        		datosPolitica.createCell(3).setCellValue(politica.getAno());
        		datosPolitica.createCell(4).setCellValue(politica.getEncuesta().getId());
        	}
        }
        
     // Se crea la hoja para las organizaciones
        HSSFSheet organizacionesSheet = libro.createSheet("Organizaciones");

        // Se crea una fila dentro de la hoja
        HSSFRow encabezadoOrganizaciones = organizacionesSheet.createRow(0);
        
        log.info("Se crea la hoja Organizaciones: ");
        
        encabezadoOrganizaciones.createCell(0).setCellValue("Item");
        encabezadoOrganizaciones.createCell(1).setCellValue("Tipo Organización");
        encabezadoOrganizaciones.createCell(2).setCellValue("Nombre");
        encabezadoOrganizaciones.createCell(3).setCellValue("Tipo Actividad");
        encabezadoOrganizaciones.createCell(4).setCellValue("Contacto");
        encabezadoOrganizaciones.createCell(5).setCellValue("Teléfono");
        encabezadoOrganizaciones.createCell(6).setCellValue("Correo");
        encabezadoOrganizaciones.createCell(7).setCellValue("Dirección");
        encabezadoOrganizaciones.createCell(8).setCellValue("Encuesta");
        
        List<Organizaciones> organizaciones = encuesta.getOrganizaciones();
        
        for (int i = 0; i < organizaciones.size(); ++i) {
        	Organizaciones org = organizaciones.get(i);
        	if(org.getId() > 0) {
        		HSSFRow datosOrg = organizacionesSheet.createRow(i + 1);
        		datosOrg.createCell(0).setCellValue(org.getId());
        		datosOrg.createCell(1).setCellValue(org.getIdOrganizacion().getNombre());
        		datosOrg.createCell(2).setCellValue(org.getNombre());
        		datosOrg.createCell(3).setCellValue(org.getTipoActividad());
        		datosOrg.createCell(4).setCellValue(org.getContacto());
        		datosOrg.createCell(5).setCellValue(org.getTelefono());
        		datosOrg.createCell(6).setCellValue(org.getCorreo());
        		datosOrg.createCell(7).setCellValue(org.getDireccion());
        		datosOrg.createCell(8).setCellValue(org.getEncuesta().getId());
        	}
        }
        
     // Se crea la hoja para las infraestructuras
        HSSFSheet infraSheet = libro.createSheet("Infraestructura");

        // Se crea una fila dentro de la hoja
        HSSFRow encabezadoInfra = infraSheet.createRow(0);
        
        log.info("Se crea la hoja Infraestructura: ");
        
        encabezadoInfra.createCell(0).setCellValue("Item");
        encabezadoInfra.createCell(1).setCellValue("Tipo");
        encabezadoInfra.createCell(2).setCellValue("Contacto");
        encabezadoInfra.createCell(3).setCellValue("Teléfono");
        encabezadoInfra.createCell(4).setCellValue("Correo");
        encabezadoInfra.createCell(5).setCellValue("Dirección");
        encabezadoInfra.createCell(6).setCellValue("Encuesta");
        
        List<InfraestructuraPublica> infraestructuras = encuesta.getInfraestructuras();
        
        for (int i = 0; i < infraestructuras.size(); ++i) {
        	InfraestructuraPublica infra = infraestructuras.get(i);
        	if(infra.getId() > 0) {
        		HSSFRow datosInfra = infraSheet.createRow(i + 1);
        		datosInfra.createCell(0).setCellValue(infra.getId());
        		datosInfra.createCell(1).setCellValue(infra.getTipoInfraestructura().getNombre());
        		datosInfra.createCell(2).setCellValue(infra.getContacto());
        		datosInfra.createCell(3).setCellValue(infra.getTelefono());
        		datosInfra.createCell(4).setCellValue(infra.getCorreo());
        		datosInfra.createCell(5).setCellValue(infra.getDireccion());
        		datosInfra.createCell(6).setCellValue(infra.getEncuesta().getId());
        	}
        }
        
     // Se crea la hoja para los indicadores financieros
        HSSFSheet finanzasSheet = libro.createSheet("Finanzas");

        // Se crea una fila dentro de la hoja
        HSSFRow encabezadoFinanzas = finanzasSheet.createRow(0);
        
        log.info("Se crea la hoja Finanzas: ");
        
        encabezadoFinanzas.createCell(0).setCellValue("Item");
        encabezadoFinanzas.createCell(1).setCellValue("Indicador");
        encabezadoFinanzas.createCell(2).setCellValue("Periodo");
        encabezadoFinanzas.createCell(3).setCellValue("Valor");
        encabezadoFinanzas.createCell(4).setCellValue("Observación");
        encabezadoFinanzas.createCell(5).setCellValue("Encuesta");
        
        List<Finanza> finanzas = encuesta.getFinanzas();
        
        for (int i = 0; i < finanzas.size(); ++i) {
        	Finanza finanza = finanzas.get(i);
        	if(finanza.getId() > 0) {
        		HSSFRow datosFinanza = finanzasSheet.createRow(i + 1);
        		datosFinanza.createCell(0).setCellValue(finanza.getId());
        		datosFinanza.createCell(1).setCellValue(finanza.getTipoIndicadorFinanza().getNombre());
        		datosFinanza.createCell(2).setCellValue(finanza.getPeriodo());
        		datosFinanza.createCell(3).setCellValue(finanza.getValor());
        		datosFinanza.createCell(4).setCellValue(finanza.getObservacion());
        		datosFinanza.createCell(5).setCellValue(finanza.getEncuesta().getId());
        	}
        }
        
     // Se crea la hoja para los medios de comunicación
        HSSFSheet mediosSheet = libro.createSheet("Medios Comunicaciones");

        // Se crea una fila dentro de la hoja
        HSSFRow encabezadoMedios = mediosSheet.createRow(0);
        
        log.info("Se crea la hoja Medios de Comunicacion: ");
        
        encabezadoMedios.createCell(0).setCellValue("Item");
        encabezadoMedios.createCell(1).setCellValue("Medio");
        encabezadoMedios.createCell(2).setCellValue("Nombre");
        encabezadoMedios.createCell(3).setCellValue("Contacto");
        encabezadoMedios.createCell(4).setCellValue("Teléfono");
        encabezadoMedios.createCell(5).setCellValue("Alcance");
        encabezadoMedios.createCell(6).setCellValue("Es público");
        encabezadoMedios.createCell(7).setCellValue("Encuesta");
        
        List<MediosDeComunicacion> medios = encuesta.getMedios();
        
        for (int i = 0; i < medios.size(); ++i) {
        	MediosDeComunicacion medio = medios.get(i);
        	if(medio.getId() > 0) {
        		HSSFRow datosMedio = mediosSheet.createRow(i + 1);
        		datosMedio.createCell(0).setCellValue(medio.getId());
        		datosMedio.createCell(1).setCellValue(medio.getTipoMedio().getNombre());
        		datosMedio.createCell(2).setCellValue(medio.getNombre());
        		datosMedio.createCell(3).setCellValue(medio.getContacto());
        		datosMedio.createCell(4).setCellValue(medio.getTelefono());
        		datosMedio.createCell(5).setCellValue(medio.getAlcance());
        		datosMedio.createCell(6).setCellValue(medio.getPublico() ? "SI" : "NO");
        		datosMedio.createCell(7).setCellValue(medio.getEncuesta().getId());
        	}
        }
        
     // Se crea la hoja para los productos
        HSSFSheet productosSheet = libro.createSheet("Productos");

        // Se crea una fila dentro de la hoja
        HSSFRow encabezadoProductos = productosSheet.createRow(0);
        
        log.info("Se crea la hoja Productos: ");
        
        encabezadoProductos.createCell(0).setCellValue("Item");
        encabezadoProductos.createCell(1).setCellValue("Producto");
        encabezadoProductos.createCell(2).setCellValue("Encuesta");
        
        List<Producto> productos = encuesta.getProductos();
        
        for (int i = 0; i < productos.size(); ++i) {
        	Producto prod = productos.get(i);
        	if(prod.getId() > 0) {
        		HSSFRow datosProducto = productosSheet.createRow(i + 1);
        		datosProducto.createCell(0).setCellValue(prod.getId());
        		datosProducto.createCell(1).setCellValue(prod.getNombre());
        		datosProducto.createCell(2).setCellValue(prod.getEncuesta().getId());
        	}
        }
        
     // Se salva el libro.
        try {
        	
        	log.info("Entra al try para guardar el libro: ");
        	File file;
			//file = new File("/home/enarvaezo/code/datacom-project/upload/holamundo.xls");
			file = rutaArchivo.toFile();
//            FileOutputStream elFichero = new FileOutputStream("/home/enarvaezo/code/datacom-project/upload/holamundo.xls");
            FileOutputStream elFichero = new FileOutputStream(rutaArchivo.toFile());
            libro.write(elFichero);
            elFichero.close();
            return Files.readAllBytes(file.toPath());
        } catch (Exception e) {
        	log.error("Error en el servicio: " + e.getMessage());
            e.printStackTrace();
        }
		
//		try {
//			FileInputStream archivo = new FileInputStream("/home/enarvaezo/code/datacom-project/upload/archivo.xls");
//			
//			workbook = new XSSFWorkbook(archivo);
//			workbook.removeSheetAt(0);
//			workbook.createSheet();
//			XSSFSheet sheet = workbook.getSheetAt(0);
//			workbook.setSheetName(0, "Ficha Municipal");
//			
//			XSSFRow encabezado  = sheet.createRow(0);
//			
//			encabezado.createCell(0).setCellValue("Identificacion");
//			
//			File file;
//			file = new File("/home/enarvaezo/code/datacom-project/upload/archivo.xls");
//			
//			try (FileOutputStream fileOuS = new FileOutputStream(file)) {
//				if (file.exists()) {
//				}
//				workbook.write(fileOuS);
//				workbook.setForceFormulaRecalculation(true);
//				fileOuS.flush();
//				fileOuS.close();
//				workbook.getForceFormulaRecalculation();
//				return Files.readAllBytes(file.toPath());
//			} catch (FileNotFoundException e) {
//				e.printStackTrace();
//			} catch (IOException e) {
//				e.printStackTrace();
//			}
//			
//		} catch (Exception e) {
//			// TODO: handle exception
//		}
		
		return null;
	}
	
	public Path getPath(String nombreArchivo) {
		return Paths.get(this.pathFile + DIRECTORIO_UPLOAD).resolve(nombreArchivo).toAbsolutePath();
	}

}
