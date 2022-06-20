package co.com.datacom.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.com.datacom.entity.InfraestructuraSalud;
import co.com.datacom.repository.IInfraestructuraSaludRepository;
import co.com.datacom.service.IInfraestructuraSaludService;

@Service
public class InfraestructuraSaludServiceImpl implements IInfraestructuraSaludService {
	
	@Autowired
	private IInfraestructuraSaludRepository repository;

	@Override
	public Long guardar(InfraestructuraSalud t) throws Exception {
		return repository.save(t).getId();
	}

	@Override
	public List<InfraestructuraSalud> listar() throws Exception {
		return repository.findAll();
	}

	@Override
	public Optional<InfraestructuraSalud> listarPorId(Long id) throws Exception {
		return repository.findById(id);
	}

}
