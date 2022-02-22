package co.com.datacom.service;

import co.com.datacom.entity.Departamento;

import java.util.List;

public interface DepartamentoService extends IGenericoService<Departamento> {
    List<Departamento> listarPorIdPais(Long idPais);
}
