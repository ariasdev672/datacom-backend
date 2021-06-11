package co.com.datacom.service.impl;

import co.com.datacom.entity.ParticipacionCiudadana;
import co.com.datacom.repository.ParticipacionCiudadanaRepository;
import co.com.datacom.service.ParticipacionCuidadanaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ParticipacionCiudadanaServiceImpl implements ParticipacionCuidadanaService {

    @Autowired
    private ParticipacionCiudadanaRepository participacionCiudadanaRepository;

    @Override
    public Long guardar(ParticipacionCiudadana participacionCiudadana) throws Exception {
        return participacionCiudadanaRepository.save(participacionCiudadana).getId();
    }

    @Override
    public List<ParticipacionCiudadana> listar() throws Exception {
        return participacionCiudadanaRepository.findAll();
    }

    @Override
    public Optional<ParticipacionCiudadana> listarPorId(Long id) throws Exception {
        return participacionCiudadanaRepository.findById(id);
    }

    @Override
    public List<ParticipacionCiudadana> listarPorEncuesta(Long id) {
        return participacionCiudadanaRepository.findByEncuesta_Id(id);
    }
}
