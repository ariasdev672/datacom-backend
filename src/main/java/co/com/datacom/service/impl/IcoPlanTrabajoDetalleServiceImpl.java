package co.com.datacom.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.com.datacom.entity.IcoPlanTrabajoDetalle;
import co.com.datacom.repository.IIcoPlanTrabajoDetalleRepository;
import co.com.datacom.service.IIcoPlanTrabajoDetalleService;

@Service
public class IcoPlanTrabajoDetalleServiceImpl implements IIcoPlanTrabajoDetalleService {
	
	@Autowired
	private IIcoPlanTrabajoDetalleRepository repository;

	@Override
	public Long guardar(IcoPlanTrabajoDetalle t) throws Exception {
		return repository.save(t).getId();
	}

	@Override
	public List<IcoPlanTrabajoDetalle> listar() throws Exception {
		return repository.findAll();
	}

	@Override
	public Optional<IcoPlanTrabajoDetalle> listarPorId(Long id) throws Exception {
		return repository.findById(id);
	}

}
