package co.com.datacom.service.impl;

import java.util.List;
import java.util.Optional;

import co.com.datacom.projections.IcoEvaluacionProjection;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import co.com.datacom.entity.IcoEvaluacion;
import co.com.datacom.repository.IIcoEvaluacionRepository;
import co.com.datacom.service.IIcoEvaluacionService;

@Service
public class IcoEvaluacionServiceImpl implements IIcoEvaluacionService {
	
	@Autowired
	private IIcoEvaluacionRepository repository;

	@Override
	public Long guardar(IcoEvaluacion t) throws Exception {
		return repository.save(t).getId();
	}

	@Override
	public List<IcoEvaluacion> listar() throws Exception {
		return repository.findAll();
	}

	@Override
	public Optional<IcoEvaluacion> listarPorId(Long id) throws Exception {
		return repository.findById(id);
	}

	@Override
	public List<IcoEvaluacion> listarPorJacId(long jacID) {
		return repository.listarPorJacId(jacID);
	}

	@Override
	public Page<IcoEvaluacionProjection> listarIcos(String filter, Pageable pageable) {
		return repository.listarIcos(filter, pageable);
	}

}
