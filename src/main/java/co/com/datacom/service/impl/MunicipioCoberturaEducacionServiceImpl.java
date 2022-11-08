package co.com.datacom.service.impl;

import co.com.datacom.dto.MunicipioCoberturaEducacionDTO;
import co.com.datacom.dto.MunicipioPruebasSaberDTO;
import co.com.datacom.repository.MunicipioCoberturaEducacionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MunicipioCoberturaEducacionServiceImpl {

    @Autowired
    private MunicipioCoberturaEducacionRepository repository;

    public List<MunicipioCoberturaEducacionDTO> listar(Long depto){
        return repository.listar(depto);
    }

    public List<MunicipioPruebasSaberDTO> pruebasSaber(Long depto){
        return repository.pruebasSaber(depto);
    }
}
