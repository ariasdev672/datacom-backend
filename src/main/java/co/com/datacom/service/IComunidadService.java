package co.com.datacom.service;

import java.util.List;

import co.com.datacom.entity.Comunidad;
import co.com.datacom.entity.Municipio;

public interface IComunidadService extends IGenericoService<Comunidad> {
	
	List<Comunidad> listarPorMunicipioId(Long municipioID);

}
