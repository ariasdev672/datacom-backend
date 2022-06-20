package co.com.datacom.service;

import co.com.datacom.entity.IcoPlanTrabajo;

public interface IIcoPlanTrabajoService extends IGenericoService<IcoPlanTrabajo> {
	
	IcoPlanTrabajo findByEncuestaID(Long encuestaID);

}
