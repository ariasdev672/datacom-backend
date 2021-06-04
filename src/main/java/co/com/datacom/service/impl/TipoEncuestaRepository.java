package co.com.datacom.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.com.datacom.entity.TipoEncuesta;
import co.com.datacom.repository.ITipoEncuestaRepository;
import co.com.datacom.service.ITipoEncuestaService;

@Service
public class TipoEncuestaRepository implements ITipoEncuestaService {
	
	@Autowired
	private ITipoEncuestaRepository repository;

	@Override
	public Long guardar(TipoEncuesta t) throws Exception {
		return repository.save(null).getId();
	}

	@Override
	public List<TipoEncuesta> listar() throws Exception {
		return repository.findAllByOrderByIdDesc();
	}

	@Override
	public Optional<TipoEncuesta> listarPorId(Long id) throws Exception {
		return repository.findById(id);
	}

}
