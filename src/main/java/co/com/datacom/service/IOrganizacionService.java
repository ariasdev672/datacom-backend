package co.com.datacom.service;

import java.util.List;

import co.com.datacom.dto.IOrganizacionesRecientesDTO;
import co.com.datacom.entity.Organizaciones;

public interface IOrganizacionService extends IGenericoService<Organizaciones>{
	
	List<IOrganizacionesRecientesDTO> organizacionesRecientes();

}
