package co.com.datacom.service.impl;

import co.com.datacom.dto.FilterDepartamentoDTO;
import co.com.datacom.entity.Departamento;
import co.com.datacom.repository.DepartamentoListRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartamentoListServiceImpl {

    @Autowired
    private DepartamentoListRepository repository;

    public List<FilterDepartamentoDTO> listar() throws Exception {
        return repository.listar();
    }

}
