package co.com.datacom.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.com.datacom.entity.Integrante;
import co.com.datacom.repository.IIntegranteRepository;
import co.com.datacom.service.IIntegranteService;

@Service
public class IntegranteServiceImpl implements IIntegranteService {
	
	@Autowired
	private IIntegranteRepository repository;

	@Override
	public Long guardar(Integrante t) throws Exception {
		return repository.save(t).getId();
	}

	@Override
	public List<Integrante> listar() throws Exception {
		return repository.findAll();
	}

	@Override
	public Optional<Integrante> listarPorId(Long id) throws Exception {
		return repository.findById(id);
	}

	@Override
	public void eliminarPorId(Long id) {
		repository.deleteById(id);		
	}

}
