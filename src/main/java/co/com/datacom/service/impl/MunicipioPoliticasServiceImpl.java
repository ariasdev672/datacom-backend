package co.com.datacom.service.impl;

import co.com.datacom.dto.MunicipioPoliticasDTO;
import co.com.datacom.repository.MunicipioPoliticasRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MunicipioPoliticasServiceImpl {

    @Autowired
    private MunicipioPoliticasRepository repository;

    public List<MunicipioPoliticasDTO> listar(){
        return repository.listar();
    }
}
