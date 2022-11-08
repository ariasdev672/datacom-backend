package co.com.datacom.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.com.datacom.entity.IcoIndicador;
import co.com.datacom.repository.IIcoIndicadorRepository;
import co.com.datacom.service.IIcoIndicadorservice;

@Service
public class IcoIndicadorServiceImpl implements IIcoIndicadorservice{
	
	@Autowired
	private IIcoIndicadorRepository repository;

	@Override
	public Long guardar(IcoIndicador t) throws Exception {
		return repository.save(t).getId();
	}

	@Override
	public List<IcoIndicador> listar() throws Exception {
		//return repository.findAll();
		return repository.findAllByOrderByTemaAsc();
	}

	@Override
	public Optional<IcoIndicador> listarPorId(Long id) throws Exception {
		return repository.findById(id);
	}

}
