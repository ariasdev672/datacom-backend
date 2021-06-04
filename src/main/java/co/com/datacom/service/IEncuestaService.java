package co.com.datacom.service;

import java.util.List;

import co.com.datacom.entity.Encuesta;

public interface IEncuestaService extends IGenericoService<Encuesta> {
	
	List<Encuesta> findEncuestasEnProceso();
}
