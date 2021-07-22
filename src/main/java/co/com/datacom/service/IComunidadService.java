package co.com.datacom.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import co.com.datacom.entity.Comunidad;

public interface IComunidadService extends IGenericoService<Comunidad> {
	
	List<Comunidad> listarPorMunicipioId(Long municipioID);
	
	Page<Comunidad> listarPaginados(String filter, Pageable pageable);

}
