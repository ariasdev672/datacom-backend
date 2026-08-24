package co.com.datacom.service.impl;

import co.com.datacom.entity.Categoria;
import co.com.datacom.entity.Parametro;
import co.com.datacom.repository.ParametroRepository;
import co.com.datacom.service.ParametroService;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ParametroServiceImpl implements ParametroService {

    @Autowired
    private ParametroRepository parametroRepository;

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    @Transactional
    public Long guardar(Parametro parametro) throws Exception {
        if (parametro.getCategoria() != null && parametro.getCategoria().getId() != null) {
            Categoria c = entityManager.find(Categoria.class, parametro.getCategoria().getId());
            if (c == null) {
                throw new RuntimeException("Categoria no encontrada con id: " + parametro.getCategoria().getId());
            }
            parametro.setCategoria(c);
        }
        parametro = entityManager.merge(parametro);
        return parametro.getId();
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
