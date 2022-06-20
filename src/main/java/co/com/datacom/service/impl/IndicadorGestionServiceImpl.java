package co.com.datacom.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.com.datacom.entity.IndicadoresDeGestion;
import co.com.datacom.repository.IIndicadorGestionRepository;
import co.com.datacom.service.IIndicadorGestionService;

@Service
public class IndicadorGestionServiceImpl implements IIndicadorGestionService{
	
	@Autowired
	private IIndicadorGestionRepository repository;

	@Override
	public Long guardar(IndicadoresDeGestion t) throws Exception {
		return repository.save(t).getId();
	}

	@Override
	public List<IndicadoresDeGestion> listar() throws Exception {
		return repository.findAll();
	}

	@Override
	public Optional<IndicadoresDeGestion> listarPorId(Long id) throws Exception {
		return repository.findById(id);
	}

}
