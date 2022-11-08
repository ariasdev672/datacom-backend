package co.com.datacom.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.com.datacom.entity.IcoDetalleAutoevaluacion;
import co.com.datacom.repository.IIcoDetalleAutoevaluacionRepository;
import co.com.datacom.service.IIcoDetalleAutoevaluacionService;

@Service
public class IcoDetalleAutoevaluacionServiceImpl implements IIcoDetalleAutoevaluacionService {
	
	@Autowired
	private IIcoDetalleAutoevaluacionRepository repository;

	@Override
	public Long guardar(IcoDetalleAutoevaluacion t) throws Exception {
		return repository.save(t).getId();
	}

	@Override
	public List<IcoDetalleAutoevaluacion> listar() throws Exception {
		return repository.findAll();
	}

	@Override
	public Optional<IcoDetalleAutoevaluacion> listarPorId(Long id) throws Exception {
		return repository.findById(id);
	}
	
	

}
