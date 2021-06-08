package co.com.datacom.service;

import co.com.datacom.entity.ComiteEmergencia;

import java.util.List;

public interface ComiteDeEmergenciaService extends IGenericoService<ComiteEmergencia>{
    List<ComiteEmergencia> listarPorEncuesta(Long id) throws Exception;
}
