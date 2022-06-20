package co.com.datacom.service.impl;

import co.com.datacom.dto.FilterMunicipioDTO;
import co.com.datacom.repository.FilterMunicipiosByNameRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FilterMunicipiosByNameServiceImpl {

    @Autowired
    private FilterMunicipiosByNameRepository repository;

    public List<FilterMunicipioDTO> all(String filter){
        return this.repository.filtrar(filter);
    }

}
