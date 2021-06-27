package co.com.datacom.service.impl;

import co.com.datacom.entity.ContratosJac;
import co.com.datacom.repository.ContratosJacRepository;
import co.com.datacom.service.ContratosJacService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ContratosJacServiceImpl implements ContratosJacService {

    @Autowired
    private ContratosJacRepository contratosJacRepository;
    
    @Override
    public List<ContratosJac> listaPorJac(Long id) {
        return contratosJacRepository.findByJac_Id(id) ;
    }

    @Override
    public Long guardar(ContratosJac contratosJac) throws Exception {
        return contratosJacRepository.save(contratosJac).getId();
    }

    @Override
    public List<ContratosJac> listar() throws Exception {
        return contratosJacRepository.findAll();
    }

    @Override
    public Optional<ContratosJac> listarPorId(Long id) throws Exception {
        return contratosJacRepository.findById(id);
    }
}
