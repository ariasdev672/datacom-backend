package co.com.datacom.service;

import co.com.datacom.entity.ContratosJac;

import java.util.List;

public interface ContratosJacService extends IGenericoService<ContratosJac> {
List<ContratosJac> listaPorJac(Long id);

}
