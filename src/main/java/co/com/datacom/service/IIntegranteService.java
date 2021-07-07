package co.com.datacom.service;

import co.com.datacom.entity.Integrante;

public interface IIntegranteService extends IGenericoService<Integrante> {
	
	void eliminarPorId(Long id);

}
