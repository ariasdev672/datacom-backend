package co.com.datacom.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.com.datacom.entity.Ecosistema;
import co.com.datacom.repository.IEcosistemaRepository;
import co.com.datacom.service.IEcosistemaService;

@Service
public class EcosistemaServiceImpl implements IEcosistemaService {
	
	@Autowired
	private IEcosistemaRepository repository;

	@Override
	public Long guardar(Ecosistema t) throws Exception {
		return repository.save(t).getId();
	}

	@Override
	public List<Ecosistema> listar() throws Exception {
		return repository.findAll();
	}

	@Override
	public Optional<Ecosistema> listarPorId(Long id) throws Exception {
		return repository.findById(id);
	}

}
