package co.com.datacom.service.impl;

import co.com.datacom.entity.Pais;
import co.com.datacom.repository.PaisRepository;
import co.com.datacom.service.PaisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PaisServiceImpl implements PaisService {

    @Autowired
    private PaisRepository paisRepository;

    @Override
    public Long guardar(Pais pais) throws Exception {
        return paisRepository.save(pais).getId();
    }

    @Override
    public List<Pais> listar() throws Exception {
        return paisRepository.findAll();
    }

    @Override
    public Optional<Pais> listarPorId(Long id) throws Exception {
        return paisRepository.findById(id);
    }
}
