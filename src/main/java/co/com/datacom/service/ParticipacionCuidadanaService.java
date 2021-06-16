package co.com.datacom.service;

import co.com.datacom.entity.ParticipacionCiudadana;

import java.util.List;
import java.util.Optional;

public interface ParticipacionCuidadanaService extends IGenericoService<ParticipacionCiudadana>{
    List<ParticipacionCiudadana> listarPorEncuesta(Long id);
}
