package co.com.datacom.service;

import co.com.datacom.entity.IcoPlanTrabajo;
import co.com.datacom.projections.IcoPlanTrabajoProjection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IIcoPlanTrabajoService extends IGenericoService<IcoPlanTrabajo> {
	
	IcoPlanTrabajo findByEncuestaID(Long encuestaID);

	Page<IcoPlanTrabajoProjection> planesDeTrabajo(String filtro, Pageable pageable);

}
