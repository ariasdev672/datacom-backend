package co.com.datacom.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.com.datacom.entity.Encuesta;
import co.com.datacom.repository.IEncuestaRepository;
import co.com.datacom.service.IEncuestaService;
@Service
public class EncuestaServiceImpl implements IEncuestaService {
	
	@Autowired
	private IEncuestaRepository repository;

	@Override
	public Long guardar(Encuesta t) throws Exception {
		return repository.save(t).getId();
	}

	@Override
	public List<Encuesta> listar() throws Exception {
		return repository.findAllByOrderByIdDesc();
	}

	@Override
	public Optional<Encuesta> listarPorId(Long id) throws Exception {
		return repository.findById(id);
	}

	@Override
	public List<Encuesta> findEncuestasEnProceso() {
		return repository.findByEncuestaCerradaFalse();
	}

}
