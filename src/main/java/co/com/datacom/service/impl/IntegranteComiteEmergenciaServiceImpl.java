package co.com.datacom.service.impl;

import co.com.datacom.entity.IntegrantesComiteEmergencia;
import co.com.datacom.repository.IIntegranteComiteEmergenciaRepository;
import co.com.datacom.service.IIntegranteComiteEmergenciaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class IntegranteComiteEmergenciaServiceImpl implements IIntegranteComiteEmergenciaService {

    @Autowired
    private IIntegranteComiteEmergenciaRepository iIntegranteComiteEmergenciaRepository;

    @Override
    public Long guardar(IntegrantesComiteEmergencia integrantesComiteEmergencia) throws Exception {
        return iIntegranteComiteEmergenciaRepository.save(integrantesComiteEmergencia).getId();
    }

    @Override
    public List<IntegrantesComiteEmergencia> listar() throws Exception {
        return iIntegranteComiteEmergenciaRepository.findAll();
    }

    @Override
    public Optional<IntegrantesComiteEmergencia> listarPorId(Long id) throws Exception {
        return iIntegranteComiteEmergenciaRepository.findById(id);
    }

    @Override
    public List<IntegrantesComiteEmergencia> listarPorComite(Long id) {
        return iIntegranteComiteEmergenciaRepository.findByComiteEmergencia_Id(id);
    }

    @Override
    public void eliminarPorId(Long id) {
        iIntegranteComiteEmergenciaRepository.deleteById(id);
    }
}
