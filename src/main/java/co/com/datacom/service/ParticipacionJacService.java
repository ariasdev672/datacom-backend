package co.com.datacom.service;

import co.com.datacom.entity.ParticipacionJac;

import java.util.List;

public interface ParticipacionJacService extends IGenericoService<ParticipacionJac>{

    List<ParticipacionJac> listarPorJac(Long id);
}
