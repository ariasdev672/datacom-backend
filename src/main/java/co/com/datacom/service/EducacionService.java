package co.com.datacom.service;

import co.com.datacom.entity.Educacion;

public interface EducacionService extends IGenericoService<Educacion>{
	
	void eliminarPorId(Long id);
	
}
