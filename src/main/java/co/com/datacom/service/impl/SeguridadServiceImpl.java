package co.com.datacom.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.com.datacom.entity.Seguridad;
import co.com.datacom.repository.ISeguridadRepository;
import co.com.datacom.service.ISeguridadService;

@Service
public class SeguridadServiceImpl implements ISeguridadService {
	
	@Autowired
	private ISeguridadRepository repository;

	@Override
	public Long guardar(Seguridad t) throws Exception {
		return repository.save(t).getId();
	}

	@Override
	public List<Seguridad> listar() throws Exception {
		return repository.findAll();
	}

	@Override
	public Optional<Seguridad> listarPorId(Long id) throws Exception {
		return repository.findById(id);
	}

}
