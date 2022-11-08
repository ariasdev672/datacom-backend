package co.com.datacom.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.com.datacom.entity.MediosDeComunicacion;
import co.com.datacom.repository.IMedioDeComunicacionRepository;
import co.com.datacom.service.IMedioDeComunicacionService;

@Service
public class MedioDeComunicacionServiceImpl implements IMedioDeComunicacionService {
	
	@Autowired
	private IMedioDeComunicacionRepository repository;

	@Override
	public Long guardar(MediosDeComunicacion t) throws Exception {
		return repository.save(t).getId();
	}

	@Override
	public List<MediosDeComunicacion> listar() throws Exception {
		return repository.findAll();
	}

	@Override
	public Optional<MediosDeComunicacion> listarPorId(Long id) throws Exception {
		return repository.findById(id);
	}

}
