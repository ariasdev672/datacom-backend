package co.com.datacom.service;

import java.util.List;

import co.com.datacom.entity.ServicioInfraestructuraSalud;

public interface IServicioInfraestructuraSaludService extends IGenericoService<ServicioInfraestructuraSalud> {

	List<ServicioInfraestructuraSalud> listarPorIdInstitucion(Long institucionID);
	
	void eliminarPorId(Long id);
}
