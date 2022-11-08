package co.com.datacom.repository;

import co.com.datacom.projections.IcoEvaluacionProjection;
import co.com.datacom.projections.IcoPlanTrabajoProjection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.com.datacom.entity.IcoPlanTrabajo;

@Repository
public interface IIcoPlanTrabajoRepository extends JpaRepository<IcoPlanTrabajo, Long> {
	
	@Query(value="SELECT p FROM IcoPlanTrabajo p WHERE p.jac.id=:id")
	IcoPlanTrabajo findByEncuestaID(@Param("id") Long id);

	@Query(value = "select \n" +
			"ipt.id evaluacionId,\n" +
			"j.no_rut rut, \n" +
			"CONCAT(\"( \", m.nombreMunicipio, \" - \", c.nombre_comunidad, \" )\") ubicacion, \n" +
			"j.nombre jac, ipt.titulo, ipt.usuario_creacion encuestador, ipt.fecha_creacion fecha from ico_plan_trabajo ipt\n" +
			"left join jac j on (ipt.jac_id = j.id)\n" +
			"left join comunidad c on (j.comunidad_id = c.id)\n" +
			"left join municipio m on (c.municipio_id = m.id)\n" +
			"where j.nombre LIKE %:filter% or ipt.usuario_creacion LIKE %:filter%\n" +
			"order by ipt.id desc",
			countQuery = "select \n" +
					"count(*),\n" +
					"from ico_plan_trabajo ipt\n" +
					"left join jac j on (ipt.jac_id = j.id)\n" +
					"left join comunidad c on (j.comunidad_id = c.id)\n" +
					"left join municipio m on (c.municipio_id = m.id)\n" +
					"where j.nombre LIKE %:filter% or ipt.usuario_creacion LIKE %:filter%\n" +
					"order by ipt.id desc",
			nativeQuery=true)
	Page<IcoPlanTrabajoProjection> planesDeTrabajo(@Param("filter") String filter, Pageable pageable);

}
