package co.com.datacom.service;

import co.com.datacom.entity.Parametro;

import java.util.List;
import java.util.Optional;

public interface ParametroService extends IGenericoService<Parametro>{

    List<Parametro> findByCategoria(List<String> categoria);
    Parametro findFirstByCategoriaAndEstadoActivo(String categoriaCode);
}
