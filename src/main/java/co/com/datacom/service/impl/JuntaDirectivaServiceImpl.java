package co.com.datacom.service.impl;

import co.com.datacom.entity.JuntaDirectivaJac;
import co.com.datacom.repository.JuntaDirectivaJacRepository;
import co.com.datacom.service.JuntaDIrectivaJacService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class JuntaDirectivaServiceImpl implements JuntaDIrectivaJacService {

    @Autowired
    private JuntaDirectivaJacRepository juntaDirectivaJacRepository;

    @Override
    public Long guardar(JuntaDirectivaJac juntaDirectivaJac) throws Exception {
        return juntaDirectivaJacRepository.save(juntaDirectivaJac).getId();
    }

    @Override
    public List<JuntaDirectivaJac> listar() throws Exception {
        return juntaDirectivaJacRepository.findAll();
    }

    @Override
    public Optional<JuntaDirectivaJac> listarPorId(Long id) throws Exception {
        return juntaDirectivaJacRepository.findById(id);
    }

    @Override
    public List<JuntaDirectivaJac> buscarPorJac(Long id) {
        return juntaDirectivaJacRepository.findByJac_Id(id);
    }
}
