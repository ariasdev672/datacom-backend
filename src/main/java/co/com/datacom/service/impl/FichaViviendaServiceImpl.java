package co.com.datacom.service.impl;

import co.com.datacom.entity.FichaVivienda;
import co.com.datacom.repository.FichaviviendaRepository;
import co.com.datacom.service.FichaViviendaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FichaViviendaServiceImpl implements FichaViviendaService {

    @Autowired
    private FichaviviendaRepository fichaviviendaRepository;

    @Override
    public Long guardar(FichaVivienda fichaVivienda) throws Exception {
        return fichaviviendaRepository.save(fichaVivienda).getId();
    }

    @Override
    public List<FichaVivienda> listar() throws Exception {
        return fichaviviendaRepository.findAll();
    }

    @Override
    public Optional<FichaVivienda> listarPorId(Long id) throws Exception {
        return fichaviviendaRepository.findById(id);
    }
}
