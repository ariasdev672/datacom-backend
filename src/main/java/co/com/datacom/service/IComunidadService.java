package co.com.datacom.service;

import java.util.List;

import co.com.datacom.dto.RangoEtareoDTO;
import co.com.datacom.dto.ViviendaListDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import co.com.datacom.entity.Comunidad;
import co.com.datacom.projections.ComunidadProjection;
import co.com.datacom.projections.EncuestaProjection;

public interface IComunidadService extends IGenericoService<Comunidad> {
	
	List<Comunidad> listarPorMunicipioId(Long municipioID);
	
	Page<Comunidad> listarPaginados(String filter, Pageable pageable);
	
	Page<ComunidadProjection> findByEncuestaComunidad(String filter, Pageable pageable);

	Page<ViviendaListDTO> findByEncuestaVivienda(String filter, Pageable pageable);

	List<RangoEtareoDTO> poblacionEtarea(Long comunidadID);

}
