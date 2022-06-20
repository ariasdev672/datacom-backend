package co.com.datacom.reportes.service;

import java.io.FileNotFoundException;
import java.sql.SQLException;

import co.com.datacom.reportes.dto.RVEncuestadorDTO;
import net.sf.jasperreports.engine.JRException;

public interface IReportesViviendaService {
	
	public byte[] viviendaPorEncuestador(RVEncuestadorDTO filtros) throws FileNotFoundException, JRException, SQLException;
	
	public byte[] viviendaPorComunidad(Long comunidadID) throws FileNotFoundException, JRException, SQLException;

}
