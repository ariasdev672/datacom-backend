package co.com.datacom.service.impl;

import co.com.datacom.entity.ParticipacionJac;
import co.com.datacom.repository.ParticipacionJacRepository;
import co.com.datacom.service.ParticipacionJacService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ParticipacionJacServiceImpl implements ParticipacionJacService {

    @Autowired
    private ParticipacionJacRepository participacionJacRepository;

    @Override
    public Long guardar(ParticipacionJac participacionJac) throws Exception {
        return participacionJacRepository.save(participacionJac).getId();
    }

    @Override
    public List<ParticipacionJac> listar() throws Exception {
        return participacionJacRepository.findAll();
    }

    @Override
    public Optional<ParticipacionJac> listarPorId(Long id) throws Exception {
        return participacionJacRepository.findById(id);
    }

    @Override
    public List<ParticipacionJac> listarPorJac(Long id) {
        return participacionJacRepository.findByJac_Id(id);
    }
}
