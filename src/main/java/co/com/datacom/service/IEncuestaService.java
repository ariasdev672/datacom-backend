package co.com.datacom.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import co.com.datacom.dto.IAutoevaluacionDTO;
import co.com.datacom.dto.ITotalEncuestasPorDepartamento;
import co.com.datacom.dto.ITotalEncuestasPorModulosDTO;
import co.com.datacom.entity.Encuesta;

public interface IEncuestaService extends IGenericoService<Encuesta> {
	
	Page<Encuesta> findEncuestasEnProceso(Pageable pageable);
	
	Page<Encuesta> findEncuestasCerradas(Pageable pageable);
	
	Long actualizar(Encuesta e);
	
	List<IAutoevaluacionDTO> findByTipoEncuesta(Long tipoEncuestaID);
	
	List<ITotalEncuestasPorModulosDTO> totalEncuestasPorModulo();
	
	List<ITotalEncuestasPorDepartamento> totalEncuestasPorDepartamento();
	
}
