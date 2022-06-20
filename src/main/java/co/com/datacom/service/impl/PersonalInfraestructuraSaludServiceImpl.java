package co.com.datacom.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.com.datacom.entity.PersonaInfraestructuraSalud;
import co.com.datacom.repository.IPersonalInfraestructuraSaludRepository;
import co.com.datacom.service.IPersonalInfraestructuraSaludService;

@Service
public class PersonalInfraestructuraSaludServiceImpl implements IPersonalInfraestructuraSaludService {

	@Autowired
	private IPersonalInfraestructuraSaludRepository repository;
	
	@Override
	public Long guardar(PersonaInfraestructuraSalud t) throws Exception {
		return repository.save(t).getId();
	}

	@Override
	public List<PersonaInfraestructuraSalud> listar() throws Exception {
		return repository.findAll();
	}

	@Override
	public Optional<PersonaInfraestructuraSalud> listarPorId(Long id) throws Exception {
		return repository.findById(id);
	}

	@Override
	public List<PersonaInfraestructuraSalud> listarPorIdInstitucion(Long institucionID) {
		return repository.findByInstitucion_Id(institucionID);
	}

	@Override
	public void eliminarPorId(Long id) {
		repository.deleteById(id);		
	}

}
