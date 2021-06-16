package co.com.datacom.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.com.datacom.entity.InformacionVivienda;
import co.com.datacom.repository.IInformacionViviendaRepository;
import co.com.datacom.service.IInformacionViviendaService;

@Service
public class InformacionViviendaServiceImpl implements IInformacionViviendaService {
	
	@Autowired
	private IInformacionViviendaRepository repository;

	@Override
	public Long guardar(InformacionVivienda t) throws Exception {
		return repository.save(t).getId();
	}

	@Override
	public List<InformacionVivienda> listar() throws Exception {
		return repository.findAll();
	}

	@Override
	public Optional<InformacionVivienda> listarPorId(Long id) throws Exception {
		return repository.findById(id);
	}

}
