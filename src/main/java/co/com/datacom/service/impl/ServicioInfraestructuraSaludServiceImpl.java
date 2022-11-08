package co.com.datacom.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.com.datacom.entity.ServicioInfraestructuraSalud;
import co.com.datacom.repository.IServicioInfraestructuraSaludRepository;
import co.com.datacom.service.IServicioInfraestructuraSaludService;

@Service
public class ServicioInfraestructuraSaludServiceImpl implements IServicioInfraestructuraSaludService {

	@Autowired
	private IServicioInfraestructuraSaludRepository repository;
	
	@Override
	public Long guardar(ServicioInfraestructuraSalud t) throws Exception {
		return repository.save(t).getId();
	}

	@Override
	public List<ServicioInfraestructuraSalud> listar() throws Exception {
		return repository.findAll();
	}

	@Override
	public Optional<ServicioInfraestructuraSalud> listarPorId(Long id) throws Exception {
		return repository.findById(id);
	}

	@Override
	public List<ServicioInfraestructuraSalud> listarPorIdInstitucion(Long institucionID) {
		return repository.findByInstitucion_Id(institucionID);
	}

	@Override
	public void eliminarPorId(Long id) {
		repository.deleteById(id);
	}

}
