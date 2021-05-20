package co.com.datacom.service.impl;

import co.com.datacom.entity.PoblacionPorRangoDeEdad;
import co.com.datacom.repository.PoblacionPorRangoEdadRepository;
import co.com.datacom.service.PoblacionPorRangoEdadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class PoblacionPorRangoEdadServiceImpl implements PoblacionPorRangoEdadService {

    @Autowired
    private PoblacionPorRangoEdadRepository poblacionPorRangoEdadRepository;

    @Override
    public Long guardar(PoblacionPorRangoDeEdad poblacionPorRangoDeEdad) throws Exception {
        return poblacionPorRangoEdadRepository.save(poblacionPorRangoDeEdad).getId();
    }

    @Override
    public List<PoblacionPorRangoDeEdad> listar() throws Exception {
        return poblacionPorRangoEdadRepository.findAll();
    }

    @Override
    public Optional<PoblacionPorRangoDeEdad> listarPorId(Long id) throws Exception {
        return poblacionPorRangoEdadRepository.findById(id);
    }
    
    @Override
    public void eliminarPorId(Long id) {
    	poblacionPorRangoEdadRepository.deleteById(id);
    }
}
