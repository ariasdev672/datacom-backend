package co.com.datacom.service.impl;

import java.util.List;
import java.util.Optional;

import co.com.datacom.validators.CategoriaValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.com.datacom.entity.Categoria;
import co.com.datacom.repository.ICategoriaRepository;
import co.com.datacom.service.ICategoriaService;

@Service
public class CategoriaServiceImpl implements ICategoriaService {
	
	@Autowired
	private ICategoriaRepository repository;

	@Override
	public Long guardar(Categoria t) throws Exception {
		CategoriaValidator.validate(t);
		return repository.save(t).getId();
	}	

	@Override
	public List<Categoria> listar() throws Exception {
		return repository.findAllByOrderByIdDesc();
	}

	@Override
	public Optional<Categoria> listarPorId(Long id) throws Exception {
		return repository.findById(id);
	}

}
