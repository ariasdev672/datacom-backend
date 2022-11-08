package co.com.datacom.service;

import co.com.datacom.entity.IntegrantesComiteEmergencia;

import java.util.List;
import java.util.Optional;

public interface IIntegranteComiteEmergenciaService extends IGenericoService<IntegrantesComiteEmergencia>{
    List<IntegrantesComiteEmergencia> listarPorComite(Long id);

    public void eliminarPorId(Long id);
}
