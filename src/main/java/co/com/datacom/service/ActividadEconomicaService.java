package co.com.datacom.service;

import co.com.datacom.entity.ActividadEconomica;

import java.util.List;

public interface ActividadEconomicaService extends IGenericoService<ActividadEconomica>{
    List<ActividadEconomica> listarPorEncuesta(Long id)throws Exception;
}
