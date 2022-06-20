package co.com.datacom.service;

import co.com.datacom.entity.Parametro;

import java.util.List;

public interface ParametroService extends IGenericoService<Parametro>{

    public List<Parametro> findByCategoria(List<String> categoria);
}
