package co.com.datacom.service;

import co.com.datacom.entity.HabilidadesJac;

import java.util.List;

public interface HabilidadesJacService extends IGenericoService<HabilidadesJac>{
    List<HabilidadesJac> listaPorJac(Long id);
}
