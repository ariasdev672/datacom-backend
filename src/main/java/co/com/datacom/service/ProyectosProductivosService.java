package co.com.datacom.service;

import co.com.datacom.entity.ProyectosProductivos;

import java.util.List;

public interface ProyectosProductivosService extends IGenericoService<ProyectosProductivos>{
    List<ProyectosProductivos> listarPorJac(Long id);
}
