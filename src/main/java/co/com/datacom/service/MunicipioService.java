package co.com.datacom.service;

import co.com.datacom.entity.Municipio;

import java.util.List;

public interface MunicipioService extends IGenericoService<Municipio>{
    List<Municipio> listarPorIdDepartamento(Long idDepartamento);
}
