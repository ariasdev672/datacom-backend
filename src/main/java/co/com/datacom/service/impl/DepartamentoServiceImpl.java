package co.com.datacom.service.impl;

import co.com.datacom.entity.Departamento;
import co.com.datacom.repository.DepartamentoRepository;
import co.com.datacom.service.DepartamentoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DepartamentoServiceImpl implements DepartamentoService {

    @Autowired
    private DepartamentoRepository departamentoRepository;

    @Override
    public Long guardar(Departamento departamento) throws Exception {
        return departamentoRepository.save(departamento).getId();
    }

    @Override
    public List<Departamento> listar() throws Exception {
        return departamentoRepository.findAll();
    }

    @Override
    public Optional<Departamento> listarPorId(Long id) throws Exception {
        return departamentoRepository.findById(id);
    }

    @Override
    public List<Departamento> listarPorIdPais(Long idPais) {
        return departamentoRepository.findByPais_Id(idPais);
    }
}
