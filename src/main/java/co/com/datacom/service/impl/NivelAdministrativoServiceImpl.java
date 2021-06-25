package co.com.datacom.service.impl;

import co.com.datacom.entity.NivelAdministrativo;
import co.com.datacom.repository.NivelAdministrativoRepository;
import co.com.datacom.service.NivelAdministrativoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class NivelAdministrativoServiceImpl implements NivelAdministrativoService {

    @Autowired
    private NivelAdministrativoRepository nivelAdministrativoRepository;

    @Override
    public Long guardar(NivelAdministrativo nivelAdministrativo) throws Exception {
        return nivelAdministrativoRepository.save(nivelAdministrativo).getId();
    }

    @Override
    public List<NivelAdministrativo> listar() throws Exception {
        return nivelAdministrativoRepository.findAll();
    }

    @Override
    public Optional<NivelAdministrativo> listarPorId(Long id) throws Exception {
        return nivelAdministrativoRepository.findById(id);
    }
}
