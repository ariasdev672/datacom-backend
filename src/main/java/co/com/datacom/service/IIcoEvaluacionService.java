package co.com.datacom.service;

import java.util.List;

import co.com.datacom.entity.IcoEvaluacion;
import co.com.datacom.projections.IcoEvaluacionProjection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IIcoEvaluacionService extends IGenericoService<IcoEvaluacion> {
	
	List<IcoEvaluacion> listarPorJacId(long jacID);

	Page<IcoEvaluacionProjection> listarIcos(String filter, Pageable pageable);

}
