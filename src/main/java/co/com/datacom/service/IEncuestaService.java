package co.com.datacom.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import co.com.datacom.dto.ComunidadDTO;
import co.com.datacom.dto.IAutoevaluacionDTO;
import co.com.datacom.dto.ITotalEncuestasPorDepartamento;
import co.com.datacom.dto.ITotalEncuestasPorModulosDTO;
import co.com.datacom.entity.Encuesta;
import co.com.datacom.projections.EncuestaProjection;

public interface IEncuestaService extends IGenericoService<Encuesta> {
	
	Page<EncuestaProjection> findEncuestasEnProceso(String filter, Pageable pageable);
	
	Page<EncuestaProjection> findEncuestasCerradas(String filter, Pageable pageable);
	
	Long actualizar(Encuesta e);
	
	List<IAutoevaluacionDTO> findByTipoEncuesta(Long tipoEncuestaID);
	
	List<ITotalEncuestasPorModulosDTO> totalEncuestasPorModulo();
	
	List<ITotalEncuestasPorDepartamento> totalEncuestasPorDepartamento();	
	
	List<ComunidadDTO> listaComunidades();	
	
}
