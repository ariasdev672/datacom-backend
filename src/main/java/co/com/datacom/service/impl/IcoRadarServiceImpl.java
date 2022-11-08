package co.com.datacom.service.impl;

import co.com.datacom.dto.IcoRadarDTO;
import co.com.datacom.repository.IcoRadarRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IcoRadarServiceImpl {

    @Autowired
    private IcoRadarRepository repository;

    public List<IcoRadarDTO> listar(Long ico){
        return this.repository.listar(ico);
    }
}
