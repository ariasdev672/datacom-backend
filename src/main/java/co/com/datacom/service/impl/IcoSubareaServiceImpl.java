package co.com.datacom.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.com.datacom.entity.IcoSubarea;
import co.com.datacom.repository.IIcoSubareaRepository;
import co.com.datacom.service.IIcoSubareaService;

@Service
public class IcoSubareaServiceImpl implements IIcoSubareaService {
	
	@Autowired
	private IIcoSubareaRepository repository;

	@Override
	public Long guardar(IcoSubarea t) throws Exception {
		return repository.save(t).getId();
	}

	@Override
	public List<IcoSubarea> listar() throws Exception {
		return repository.findAll();
	}

	@Override
	public Optional<IcoSubarea> listarPorId(Long id) throws Exception {
		return repository.findById(id);
	}

}
