package co.com.datacom.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.com.datacom.entity.Role;
import co.com.datacom.repository.IRolRepository;
import co.com.datacom.service.IRolService;

@Service
public class RolServiceImpl implements IRolService {
	
	@Autowired
	private IRolRepository repository;

	@Override
	public Long guardar(Role t) throws Exception {
		return repository.save(t).getId();
	}

	@Override
	public List<Role> listar() throws Exception {
		return repository.findAll();
	}

	@Override
	public Optional<Role> listarPorId(Long id) throws Exception {
		return repository.findById(id);
	}

}
