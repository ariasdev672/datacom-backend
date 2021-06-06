package co.com.datacom.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.com.datacom.entity.AtencionPoblacionInfantil;
import co.com.datacom.repository.IAtencionPoblacionInfantilRepository;
import co.com.datacom.service.IAtencionPoblacionInfantilService;

@Service
public class AtencionPoblacionInfantilServiceImpl implements IAtencionPoblacionInfantilService {

	@Autowired
	private IAtencionPoblacionInfantilRepository repository;
	
	@Override
	public Long guardar(AtencionPoblacionInfantil t) throws Exception {
		return repository.save(t).getId();
	}

	@Override
	public List<AtencionPoblacionInfantil> listar() throws Exception {
		return repository.findAll();
	}

	@Override
	public Optional<AtencionPoblacionInfantil> listarPorId(Long id) throws Exception {
		return repository.findById(id);
	}

}
