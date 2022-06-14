package co.com.datacom.service.impl;

import co.com.datacom.dto.MunicipioIndicadoresDTO;
import co.com.datacom.repository.MunicipioIndicadoresRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MunicipioIndicadoresServiceImpl {

    @Autowired
    private MunicipioIndicadoresRepository repository;

    public List<MunicipioIndicadoresDTO> listar(Long depto){
        return this.repository.listar(depto);
    }
}
