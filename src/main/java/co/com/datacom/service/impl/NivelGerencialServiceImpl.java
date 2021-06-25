package co.com.datacom.service.impl;

import co.com.datacom.entity.NivelGerencial;
import co.com.datacom.repository.NivelAdministrativoRepository;
import co.com.datacom.repository.NivelGerencialRepository;
import co.com.datacom.service.NivelGerencialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class NivelGerencialServiceImpl implements NivelGerencialService {

    @Autowired
    private NivelGerencialRepository nivelGerencialRepository;

    @Override
    public Long guardar(NivelGerencial nivelGerencial) throws Exception {
        return nivelGerencialRepository.save(nivelGerencial).getId();
    }

    @Override
    public List<NivelGerencial> listar() throws Exception {
        return nivelGerencialRepository.findAll();
    }

    @Override
    public Optional<NivelGerencial> listarPorId(Long id) throws Exception {
        return nivelGerencialRepository.findById(id);
    }
}
