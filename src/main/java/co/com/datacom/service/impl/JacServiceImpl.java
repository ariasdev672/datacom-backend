package co.com.datacom.service.impl;

import java.util.List;
import java.util.Optional;

import co.com.datacom.projections.JacProjection;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import co.com.datacom.entity.Jac;
import co.com.datacom.repository.IJacRepository;
import co.com.datacom.service.IJacService;

@Service
public class JacServiceImpl implements IJacService {
	
	@Autowired
	private IJacRepository repository;

	@Override
	public Long guardar(Jac t) throws Exception {
		return repository.save(t).getId();
	}

	@Override
	public List<Jac> listar() throws Exception {
		return repository.findAll();
	}

	@Override
	public Optional<Jac> listarPorId(Long id) throws Exception {
		return repository.findById(id);
	}

	@Override
	public Page<JacProjection> listarJacs(String filter, Pageable pageable) {
		return repository.listarJacs(filter, pageable);
	}
}
