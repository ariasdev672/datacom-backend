package co.com.datacom.reportes.service;

import java.io.File;
import java.io.FileNotFoundException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import co.com.datacom.reportes.dto.RVEncuestadorDTO;
import lombok.extern.slf4j.Slf4j;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;

@Slf4j
@Service
public class ReportesViviendaServiceImpl implements IReportesViviendaService {
	
		
	public Connection conexion() throws ClassNotFoundException, SQLException {
		Class.forName("org.mariadb.jdbc.Driver");
        Connection conn = DriverManager.getConnection("jdbc:mariadb://localhost:13306/datacom"
                ,"root","Sonedin");
        return conn;
	}
	

	@Override
	public byte[] viviendaPorEncuestador(RVEncuestadorDTO filtros) throws FileNotFoundException, JRException, SQLException {
		
		byte[] reporte = null;
		
		Connection conn = null;
		
		//Connection conn = dataSource.getConnection();
		
		//String path = "/home/enarvaezo/code/datacom-project/reportes/";
		String path = "/home/datacom/datacom-backend/reportes/";
        
        //File file = new File("/home/enarvaezo/code/datacom-project/reportes/VEncuestador.jrxml");
		File file = new File("/home/datacom/datacom-backend/reportes/VEncuestador.jrxml");
        
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());
        
        Map<String, Object> parameters = new HashMap<>();
		
		try {
			conn = conexion();
			
			log.info("Encuestador Servicio: " + filtros.getCuenta());
        	
        	log.info("Encuestador cerrada: " + filtros.getEncuestasCerradas());
        	
        	int estado = 0;
        	if(filtros.getEncuestasCerradas()) {
        		estado = 1;
        	}
        	
        	log.info("Estado: " + estado);
        	
        	parameters.put("encuestador", filtros.getCuenta());
        	parameters.put("estado", estado);
        	//parameters.put("ruta",path);
        	
        	//JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, new net.sf.jasperreports.engine.JREmptyDataSource());
        	JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, conn);
        	
        	
        	JasperExportManager.exportReportToPdfFile(jasperPrint, path + "VEncuestador.pdf");
        	
        	reporte = JasperExportManager.exportReportToPdf(jasperPrint);
			
		}catch (Exception e) {
			log.info("Error al obtener la conexión a la BD");
		}finally {
			conn.close();
		}
		
		
        return reporte;
	}


	@Override
	public byte[] viviendaPorComunidad(Long comunidadID) throws FileNotFoundException, JRException, SQLException {
byte[] reporte = null;
		
		Connection conn = null;
		
		//Connection conn = dataSource.getConnection();
		
		//String path = "/home/enarvaezo/code/datacom-project/reportes/";
		String path = "/home/datacom/datacom-backend/reportes/";
        
        //File file = new File("/home/enarvaezo/code/datacom-project/reportes/VEncuestador.jrxml");
		File file = new File("/home/datacom/datacom-backend/reportes/ViviendaConsolidadoPorComunidad.jrxml");
        
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());
        
        Map<String, Object> parameters = new HashMap<>();
		
		try {
			conn = conexion();
			    	        	
        	log.info("Estado: " + comunidadID);
        	
        	parameters.put("comunidadID", comunidadID.toString());
        	
        	//parameters.put("ruta",path);
        	
        	//JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, new net.sf.jasperreports.engine.JREmptyDataSource());
        	JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, conn);
        	
        	
        	JasperExportManager.exportReportToPdfFile(jasperPrint, path + "ViviendaConsolidadoPorComunidad.pdf");
        	
        	reporte = JasperExportManager.exportReportToPdf(jasperPrint);
			
		}catch (Exception e) {
			log.info("Error al obtener la conexión a la BD");
		}finally {
			conn.close();
		}
		
		
        return reporte;
	}

}
