package co.com.datacom.service.impl;

import co.com.datacom.entity.InstitucionesEducativas;
import co.com.datacom.repository.InstitucionesEducativasRepository;
import co.com.datacom.service.InstitucionesEducativasService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InstitucionesEducativasServiceImpl implements InstitucionesEducativasService {

    @Autowired
    private InstitucionesEducativasRepository institucionesEducativasRepository;
    @Override
    public Long guardar(InstitucionesEducativas institucionesEducativas) throws Exception {
        return institucionesEducativasRepository.save(institucionesEducativas).getId();
    }

    @Override
    public List<InstitucionesEducativas> listar() throws Exception {
        return institucionesEducativasRepository.findAll();
    }

    @Override
    public Optional<InstitucionesEducativas> listarPorId(Long id) throws Exception {
        return institucionesEducativasRepository.findById(id);
    }
}
