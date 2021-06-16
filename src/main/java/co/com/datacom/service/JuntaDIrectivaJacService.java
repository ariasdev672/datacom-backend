package co.com.datacom.service;

import co.com.datacom.entity.JuntaDirectivaJac;

import java.util.List;

public interface JuntaDIrectivaJacService extends IGenericoService<JuntaDirectivaJac>{

    List<JuntaDirectivaJac> buscarPorJac(Long id);
}
