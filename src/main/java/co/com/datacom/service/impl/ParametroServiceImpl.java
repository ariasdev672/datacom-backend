package co.com.datacom.service.impl;

import co.com.datacom.entity.Parametro;
import co.com.datacom.repository.ParametroRepository;
import co.com.datacom.service.ParametroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ParametroServiceImpl implements ParametroService {

    @Autowired
    private ParametroRepository parametroRepository;

    @Override
    public Long guardar(Parametro parametro) throws Exception {
        return parametroRepository.save(parametro).getId();
    }

    @Override
    public List<Parametro> listar() throws Exception {
        return parametroRepository.findAll();
    }

    @Override
    public Optional<Parametro> listarPorId(Long id) throws Exception {
        return parametroRepository.findById(id);
    }

    @Override
    public List<Parametro> findByCategoria(List<String> codigos) {
        return parametroRepository.finByCategoria_Id(codigos);
    }

    @Override
    public Parametro findFirstByCategoriaAndEstadoActivo(String categoriaCode) {
        return parametroRepository.findFirstByCategoriaAndEstadoOrderByIdAsc(categoriaCode);
    }
}
