package co.com.datacom.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.com.datacom.entity.Territorio;
import co.com.datacom.repository.ITerritorioRepository;
import co.com.datacom.service.ITerritorioService;

@Service
public class TerritorioServiceImpl implements ITerritorioService {
	
	@Autowired
	private ITerritorioRepository repository;

	@Override
	public Long guardar(Territorio t) throws Exception {
		return repository.save(t).getId();
	}

	@Override
	public List<Territorio> listar() throws Exception {
		return repository.findAll();
	}

	@Override
	public Optional<Territorio> listarPorId(Long id) throws Exception {
		return repository.findById(id);
	}

}
