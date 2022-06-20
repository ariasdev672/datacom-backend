package co.com.datacom.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.com.datacom.entity.InfraestructuraPublica;
import co.com.datacom.repository.IInfraestructuraPublicaRepository;
import co.com.datacom.service.IInfraestructuraPublicaService;

@Service
public class IInfraestructuraPublicaServiceImpl implements IInfraestructuraPublicaService {
	
	@Autowired
	private IInfraestructuraPublicaRepository repository;

	@Override
	public Long guardar(InfraestructuraPublica t) throws Exception {
		return repository.save(t).getId();
	}

	@Override
	public List<InfraestructuraPublica> listar() throws Exception {
		return repository.findAll();
	}

	@Override
	public Optional<InfraestructuraPublica> listarPorId(Long id) throws Exception {
		return repository.findById(id);
	}

}
