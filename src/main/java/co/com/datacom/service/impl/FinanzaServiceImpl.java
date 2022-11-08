package co.com.datacom.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.com.datacom.entity.Finanza;
import co.com.datacom.repository.IFinanzaRepository;
import co.com.datacom.service.IFinanzaService;

@Service
public class FinanzaServiceImpl implements IFinanzaService {
	
	@Autowired
	private IFinanzaRepository repository;

	@Override
	public Long guardar(Finanza t) throws Exception {
		return repository.save(t).getId();
	}

	@Override
	public List<Finanza> listar() throws Exception {
		return repository.findAll();
	}

	@Override
	public Optional<Finanza> listarPorId(Long id) throws Exception {
		return repository.findById(id);
	}

}
