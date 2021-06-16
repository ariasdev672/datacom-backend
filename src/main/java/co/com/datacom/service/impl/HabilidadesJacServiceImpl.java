package co.com.datacom.service.impl;

import co.com.datacom.entity.HabilidadesJac;
import co.com.datacom.repository.HabilidadesJacRepository;
import co.com.datacom.service.HabilidadesJacService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class HabilidadesJacServiceImpl implements HabilidadesJacService {
    @Autowired
    private HabilidadesJacRepository habilidadesJacRepository;

    @Override
    public List<HabilidadesJac> listaPorJac(Long id) {
        return habilidadesJacRepository.findAllByJac_Id(id);
    }

    @Override
    public Long guardar(HabilidadesJac habilidadesJac) throws Exception {
        return habilidadesJacRepository.save(habilidadesJac).getId();
    }

    @Override
    public List<HabilidadesJac> listar() throws Exception {
        return habilidadesJacRepository.findAll();
    }

    @Override
    public Optional<HabilidadesJac> listarPorId(Long id) throws Exception {
        return habilidadesJacRepository.findById(id);
    }
}
