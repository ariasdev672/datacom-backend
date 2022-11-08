package co.com.datacom.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.com.datacom.entity.IcoArea;
import co.com.datacom.repository.IIcoAreaRepository;
import co.com.datacom.service.IIcoAreaService;

@Service
public class IcoAreaServiceImpl implements IIcoAreaService {
	
	@Autowired
	private IIcoAreaRepository repository;

	@Override
	public Long guardar(IcoArea t) throws Exception {
		return repository.save(t).getId();
	}

	@Override
	public List<IcoArea> listar() throws Exception {
		return repository.findAll();
	}

	@Override
	public Optional<IcoArea> listarPorId(Long id) throws Exception {
		return repository.findById(id);
	}

}
