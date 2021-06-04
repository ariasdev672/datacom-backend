package co.com.datacom.service.impl;

import co.com.datacom.entity.Educacion;
import co.com.datacom.repository.EducacionRepository;
import co.com.datacom.service.EducacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class EducacionServiceImpl implements EducacionService {

    @Autowired
    private EducacionRepository educacionRepository;

    @Override
    public Long guardar(Educacion educacion) throws Exception {
        return educacionRepository.save(educacion).getId();
    }

    @Override
    public List<Educacion> listar() throws Exception {
        return educacionRepository.findAll();
    }

    @Override
    public Optional<Educacion> listarPorId(Long id) throws Exception {
        return educacionRepository.findById(id);
    }

	@Override
	public void eliminarPorId(Long id) {
		educacionRepository.deleteById(id);
		
	}
}
