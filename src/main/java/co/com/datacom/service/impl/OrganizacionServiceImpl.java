package co.com.datacom.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.com.datacom.dto.IOrganizacionesRecientesDTO;
import co.com.datacom.entity.Organizaciones;
import co.com.datacom.repository.IOrganizacionRepository;
import co.com.datacom.service.IOrganizacionService;

@Service
public class OrganizacionServiceImpl implements IOrganizacionService {
	
	@Autowired
	private IOrganizacionRepository repository;

	@Override
	public Long guardar(Organizaciones t) throws Exception {
		return repository.save(t).getId();
	}

	@Override
	public List<Organizaciones> listar() throws Exception {
		return repository.findAll();
	}

	@Override
	public Optional<Organizaciones> listarPorId(Long id) throws Exception {
		return repository.findById(id);
	}

	@Override
	public List<IOrganizacionesRecientesDTO> organizacionesRecientes() {
		return repository.organizacionesRecientes();
	}

}
