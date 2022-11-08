package co.com.datacom.service;

import java.util.List;

import co.com.datacom.entity.PersonalInstitucionEducativa;

public interface PersonalInstitucionEducativaService extends IGenericoService<PersonalInstitucionEducativa>{

	List<PersonalInstitucionEducativa> listarPorIdInstitucion(Long institucionID);
	
	void eliminarPorId(Long id);
}
