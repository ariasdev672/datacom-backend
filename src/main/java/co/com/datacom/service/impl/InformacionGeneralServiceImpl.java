package co.com.datacom.service.impl;

import co.com.datacom.entity.InformacionGeneral;
import co.com.datacom.repository.InformacionGeneralRepository;
import co.com.datacom.service.InformacionGeneralService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InformacionGeneralServiceImpl implements InformacionGeneralService {

    @Autowired
    private InformacionGeneralRepository informacionGeneralRepository;
    @Override
    public Long guardar(InformacionGeneral informacionGeneral) throws Exception {
    	//informacionGeneral.
        return informacionGeneralRepository.save(informacionGeneral).getId();
    }

    @Override
    public List<InformacionGeneral> listar() throws Exception {
        return informacionGeneralRepository.findAll();
    }

    @Override
    public Optional<InformacionGeneral> listarPorId(Long id) throws Exception {
        return informacionGeneralRepository.findById(id);
    }	
}
