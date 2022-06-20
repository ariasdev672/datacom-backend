package co.com.datacom.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.com.datacom.entity.IcoTema;
import co.com.datacom.repository.IIcoTemaRepository;
import co.com.datacom.service.IIcoTemaService;

@Service
public class IcoTemaServiceImpl implements IIcoTemaService {
	
	@Autowired
	private IIcoTemaRepository repository;

	@Override
	public Long guardar(IcoTema t) throws Exception {
		return repository.save(t).getId();
	}

	@Override
	public List<IcoTema> listar() throws Exception {
		return repository.findAll();
	}

	@Override
	public Optional<IcoTema> listarPorId(Long id) throws Exception {
		return repository.findById(id);
	}

}
