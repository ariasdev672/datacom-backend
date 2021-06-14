package co.com.datacom.service.impl;

import co.com.datacom.entity.ProyectosProductivos;
import co.com.datacom.repository.ProyectosProductivosRepository;
import co.com.datacom.service.ProyectosProductivosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProyectosProductivosServiceImpl implements ProyectosProductivosService {

   @Autowired
   private ProyectosProductivosRepository proyectosProductivosRepository;
    @Override
    public Long guardar(ProyectosProductivos proyectosProductivos) throws Exception {
        return proyectosProductivosRepository.save(proyectosProductivos).getId();
    }

    @Override
    public List<ProyectosProductivos> listar() throws Exception {
        return proyectosProductivosRepository.findAll();
    }

    @Override
    public Optional<ProyectosProductivos> listarPorId(Long id) throws Exception {
        return proyectosProductivosRepository.findById(id);
    }

    @Override
    public List<ProyectosProductivos> listarPorJac(Long id) {
        return proyectosProductivosRepository.findAllByJac_Id(id);
    }
}
