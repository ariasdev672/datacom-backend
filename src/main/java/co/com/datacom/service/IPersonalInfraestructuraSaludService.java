package co.com.datacom.service;

import java.util.List;

import co.com.datacom.entity.PersonaInfraestructuraSalud;

public interface IPersonalInfraestructuraSaludService extends IGenericoService<PersonaInfraestructuraSalud> {

	List<PersonaInfraestructuraSalud> listarPorIdInstitucion(Long institucionID);
	
	void eliminarPorId(Long id);
}
