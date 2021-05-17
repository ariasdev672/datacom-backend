package co.com.datacom.service.impl;

import co.com.datacom.entity.Vivienda;
import co.com.datacom.repository.ViviendaRepository;
import co.com.datacom.service.ViviendaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ViviendaServiceImpl implements ViviendaService {

    @Autowired
    private ViviendaRepository viviendaRepository;

    @Override
    public Long guardar(Vivienda vivienda) throws Exception {
        return viviendaRepository.save(vivienda).getId();
    }

    @Override
    public List<Vivienda> listar() throws Exception {
        return viviendaRepository.findAll();
    }

    @Override
    public Optional<Vivienda> listarPorId(Long id) throws Exception {
        return viviendaRepository.findById(id);
    }
}
