package co.com.datacom.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.com.datacom.entity.IcoPlanTrabajo;
import co.com.datacom.repository.IIcoPlanTrabajoRepository;
import co.com.datacom.service.IIcoPlanTrabajoService;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class IcoPlanTrabajoServiceImpl implements IIcoPlanTrabajoService{
	
	@Autowired
	private IIcoPlanTrabajoRepository repository;

	@Override
	public Long guardar(IcoPlanTrabajo t) throws Exception {		
		return repository.save(t).getId();
	}

	@Override
	public List<IcoPlanTrabajo> listar() throws Exception {
		return repository.findAll();
	}

	@Override
	public Optional<IcoPlanTrabajo> listarPorId(Long id) throws Exception {
		return repository.findById(id);
	}

	@Override
	public IcoPlanTrabajo findByEncuestaID(Long encuestaID) {
		return repository.findByEncuestaID(encuestaID);
	}

}
