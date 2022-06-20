package co.com.datacom.service.impl;

import co.com.datacom.entity.ComiteEmergencia;
import co.com.datacom.repository.ComiteDeEmergenciaRepository;
import co.com.datacom.service.ComiteDeEmergenciaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ComiteDeEmergenciaServiceImpl implements ComiteDeEmergenciaService {

    @Autowired
    private ComiteDeEmergenciaRepository comiteDeEmergenciaRepository;

    @Override
    public Long guardar(ComiteEmergencia comiteEmergencia) throws Exception {
        return comiteDeEmergenciaRepository.save(comiteEmergencia).getId();
    }

    @Override
    public List<ComiteEmergencia> listar() throws Exception {
        return comiteDeEmergenciaRepository.findAll();
    }

    @Override
    public Optional<ComiteEmergencia> listarPorId(Long id) throws Exception {
        return comiteDeEmergenciaRepository.findById(id);
    }
    @Override
    public List<ComiteEmergencia> listarPorEncuesta(Long id) throws Exception {
        return comiteDeEmergenciaRepository.findByEncuesta_Id(id);
    }
}
