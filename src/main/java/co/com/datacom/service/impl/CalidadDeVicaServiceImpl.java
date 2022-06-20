package co.com.datacom.service.impl;

import co.com.datacom.entity.CalidadDeVida;
import co.com.datacom.repository.CalidadDeVidaRepository;
import co.com.datacom.service.CalidadDeVidaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CalidadDeVicaServiceImpl implements CalidadDeVidaService {

    @Autowired
    private CalidadDeVidaRepository calidadDeVidaRepository;

    @Override
    public Long guardar(CalidadDeVida calidadDeVida) throws Exception {
        return calidadDeVidaRepository.save(calidadDeVida).getId();
    }

    @Override
    public List<CalidadDeVida> listar() throws Exception {
        return calidadDeVidaRepository.findAll();
    }

    @Override
    public Optional<CalidadDeVida> listarPorId(Long id) throws Exception {
        return calidadDeVidaRepository.findById(id);
    }
}
