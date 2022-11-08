package co.com.datacom.service.impl;

import co.com.datacom.entity.Municipio;
import co.com.datacom.repository.MunicipioRepository;
import co.com.datacom.service.MunicipioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MunicipioServiceImpl implements MunicipioService {

   @Autowired
   private MunicipioRepository municipioRepository;

    @Override
    public Long guardar(Municipio municipio) throws Exception {
        return municipioRepository.save(municipio).getId();
    }

    @Override
    public List<Municipio> listar() throws Exception {
        return municipioRepository.findAll();
    }

    @Override
    public Optional<Municipio> listarPorId(Long id) throws Exception {
        return municipioRepository.findById(id);
    }

    @Override
    public List<Municipio> listarPorIdDepartamento(Long idDepartamento) {
        return municipioRepository.findByDepartamento_Id(idDepartamento);
    }
}
