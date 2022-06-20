package co.com.datacom.service.impl;

import co.com.datacom.dto.MunicipioDeficitViviendaDTO;
import co.com.datacom.repository.MunicipioDeficitViviendaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MunicipioDeficitViviendaServiceImpl {

    @Autowired
    private MunicipioDeficitViviendaRepository repository;

    public List<MunicipioDeficitViviendaDTO> listar(){
        return this.repository.listar();
    }
}
