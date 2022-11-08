package co.com.datacom.service.impl;

import java.util.List;
import java.util.Optional;

import co.com.datacom.dto.RangoEtareoDTO;
import co.com.datacom.dto.ViviendaListDTO;
import co.com.datacom.entity.Encuesta;
import co.com.datacom.repository.IEncuestaRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import co.com.datacom.entity.Comunidad;
import co.com.datacom.projections.ComunidadProjection;
import co.com.datacom.repository.IComunidadRepository;
import co.com.datacom.service.IComunidadService;

@Slf4j
@Service
public class ComunidadServiceImpl implements IComunidadService {
	
	@Autowired
	private IComunidadRepository repository;

	@Autowired
	private IEncuestaRepository encuestaRepository;

	@Override
	public Long guardar(Comunidad t) throws Exception {
		return repository.save(t).getId();
	}

	@Override
	public List<Comunidad> listar() throws Exception {
		return repository.findAll();
	}

	@Override
	public Optional<Comunidad> listarPorId(Long id) throws Exception {
		return repository.findById(id);
	}

	@Override
	public List<Comunidad> listarPorMunicipioId(Long municipioID) {
		return repository.findByMunicipio_Id(municipioID);
	}

	@Override
	public Page<Comunidad> listarPaginados(String filter, Pageable pageable) {		
		return repository.listarPaginados(filter, pageable);
	}

	@Override
	public Page<ComunidadProjection> findByEncuestaComunidad(String filter, Pageable pageable) {
		return repository.findByEncuestaComunidad(filter, pageable);
	}

	@Override
	public Page<ViviendaListDTO> findByEncuestaVivienda(String filter, Pageable pageable) {
		return this.repository.findByEncuestaVivienda(filter, pageable);
	}

	@Override
	public List<RangoEtareoDTO> poblacionEtarea(Long encuestaID) {
		Optional<Encuesta> oEncuesta = encuestaRepository.findById(encuestaID);
		if(!oEncuesta.isPresent()){
			return null;
		}
		Encuesta encuesta = oEncuesta.get();
		Long comunidadID = 0L;
		try {
			comunidadID = encuesta.getInformacionGeneral().getComunidad().getId();
		} catch (Exception e) {
			log.error("Ha ocurrido un error en la encuesta: " + e.getMessage());
		}
		return this.repository.poblacionEtarea(comunidadID);
	}

}
