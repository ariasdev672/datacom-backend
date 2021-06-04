package co.com.datacom.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.com.datacom.entity.PoliticasPublicas;
import co.com.datacom.repository.IPoliticasPublicasRepository;
import co.com.datacom.service.IPoliticasPublicasService;

@Service
public class PoliticasPublicasServiceImpl implements IPoliticasPublicasService {
	
	@Autowired
	private IPoliticasPublicasRepository repository;

	@Override
	public Long guardar(PoliticasPublicas t) throws Exception {
		return repository.save(t).getId();
	}

	@Override
	public List<PoliticasPublicas> listar() throws Exception {
		return repository.findAll();
	}

	@Override
	public Optional<PoliticasPublicas> listarPorId(Long id) throws Exception {
		return repository.findById(id);
	}

}
