package co.com.datacom.service;

import java.util.List;

import co.com.datacom.dto.IAutoevaluacionDTO;
import co.com.datacom.dto.ITotalEncuestasPorDepartamento;
import co.com.datacom.dto.ITotalEncuestasPorModulosDTO;
import co.com.datacom.entity.Encuesta;

public interface IEncuestaService extends IGenericoService<Encuesta> {
	
	List<Encuesta> findEncuestasEnProceso();
	
	List<Encuesta> findEncuestasCerradas();
	
	Long actualizar(Encuesta e);
	
	List<IAutoevaluacionDTO> findByTipoEncuesta(Long tipoEncuestaID);
	
	List<ITotalEncuestasPorModulosDTO> totalEncuestasPorModulo();
	
	List<ITotalEncuestasPorDepartamento> totalEncuestasPorDepartamento();
	
}
