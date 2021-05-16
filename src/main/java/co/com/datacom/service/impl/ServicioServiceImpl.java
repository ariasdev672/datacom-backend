package co.com.datacom.service.impl;

import co.com.datacom.entity.CoberturaEnServicios;
import co.com.datacom.repository.ServicioRepository;
import co.com.datacom.service.ServicioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ServicioServiceImpl implements ServicioService {

    @Autowired
    private ServicioRepository servicioRepository;

    @Override
    public Long guardar(CoberturaEnServicios coberturaEnServicios) throws Exception {
        return servicioRepository.save(coberturaEnServicios).getId();
    }

    @Override
    public List<CoberturaEnServicios> listar() throws Exception {
        return servicioRepository.findAll();
    }

    @Override
    public Optional<CoberturaEnServicios> listarPorId(Long id) throws Exception {
        return servicioRepository.findById(id);
    }
}
