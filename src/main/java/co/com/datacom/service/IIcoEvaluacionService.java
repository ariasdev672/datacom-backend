package co.com.datacom.service;

import java.util.List;

import co.com.datacom.entity.IcoEvaluacion;

public interface IIcoEvaluacionService extends IGenericoService<IcoEvaluacion> {
	
	List<IcoEvaluacion> listarPorJacId(long jacID);

}
