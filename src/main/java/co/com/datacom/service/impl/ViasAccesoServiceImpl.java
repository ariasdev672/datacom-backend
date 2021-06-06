package co.com.datacom.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.com.datacom.entity.ViasAcceso;
import co.com.datacom.repository.IViasAccesoRepository;
import co.com.datacom.service.IViasAccesoService;

@Service
public class ViasAccesoServiceImpl implements IViasAccesoService {
	
	@Autowired
	private IViasAccesoRepository repository;

	@Override
	public Long guardar(ViasAcceso t) throws Exception {
		return repository.save(t).getId();
	}

	@Override
	public List<ViasAcceso> listar() throws Exception {
		return repository.findAll();
	}

	@Override
	public Optional<ViasAcceso> listarPorId(Long id) throws Exception {
		return repository.findById(id);
	}

}
