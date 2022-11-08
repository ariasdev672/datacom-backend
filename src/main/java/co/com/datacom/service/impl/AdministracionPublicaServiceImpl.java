package co.com.datacom.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.com.datacom.entity.AdministracionPublica;
import co.com.datacom.repository.IAdministracionPublicaRepository;
import co.com.datacom.service.IAdministracionPublicaService;

@Service
public class AdministracionPublicaServiceImpl implements IAdministracionPublicaService {
	
	@Autowired
	private IAdministracionPublicaRepository administracionPublicaRepository;

	@Override
	public Long guardar(AdministracionPublica t) throws Exception {
		return administracionPublicaRepository.save(t).getId();
	}

	@Override
	public List<AdministracionPublica> listar() throws Exception {
		return administracionPublicaRepository.findAll();
	}

	@Override
	public Optional<AdministracionPublica> listarPorId(Long id) throws Exception {
		return administracionPublicaRepository.findById(id);
	}

}
