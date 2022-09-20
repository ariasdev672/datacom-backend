package co.com.datacom.repository;

import java.util.List;

import co.com.datacom.projections.IcoEvaluacionProjection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.com.datacom.entity.IcoEvaluacion;

@Repository
public interface IIcoEvaluacionRepository extends JpaRepository<IcoEvaluacion, Long> {

	@Query(value = "SELECT i FROM IcoEvaluacion i WHERE i.jac.id = :jacID")  
	List<IcoEvaluacion> listarPorJacId(@Param("jacID") Long jacID);

	@Query(value = "select \n" +
			"ie.id evaluacionId,\n" +
			"ie.jac_id jacId,\n" +
			"j.no_rut rut, \n" +
			"CONCAT(\"(\", d.nombreDepartamento, \", \", m.nombreMunicipio, \") - \", c.nombre_comunidad) ubicacion, \n" +
			"j.nombre jac,\n" +
			"j.representante_legal presidente,\n" +
			"j.celular,\n" +
			"ie.descripcion evaluacion, ROUND(AVG(ida.calificacion), 2) puntaje, \n" +
			"ie.fecha_creacion fecha, ie.usuario_creacion encuestador\n" +
			"from ico_detalle_autoevaluacion ida \n" +
			"inner join ico_evaluacion ie on(ida.evaluacion_id = ie.id)\n" +
			"inner join jac j on(ie.jac_id = j.id)\n" +
			"left join comunidad c on(j.comunidad_id = c.id)\n" +
			"left join municipio m on(c.municipio_id = m.id)\n" +
			"left join departamento d on(m.departamento_id = d.id)\n" +
			"where ie.usuario_creacion like %:filter% or j.nombre like %:filter%\n" +
			"group by ida.evaluacion_id  \n" +
			"order BY ie.id DESC ",
			countQuery = "select \n" +
					"count(*)\n" +
					"from ico_detalle_autoevaluacion ida \n" +
					"inner join ico_evaluacion ie on(ida.evaluacion_id = ie.id)\n" +
					"inner join jac j on(ie.jac_id = j.id)\n" +
					"left join comunidad c on(j.comunidad_id = c.id)\n" +
					"left join municipio m on(c.municipio_id = m.id)\n" +
					"left join departamento d on(m.departamento_id = d.id)\n" +
					"where ie.usuario_creacion like %:filter% or j.nombre like %:filter%\n" +
					"group by ida.evaluacion_id  \n" +
					"order BY ie.id DESC",
			nativeQuery=true)
	Page<IcoEvaluacionProjection> listarIcos(@Param("filter") String filter, Pageable pageable);

	@Query(value = "select \n" +
			"ie.id evaluacionId,\n" +
			"ie.jac_id jacId,\n" +
			"j.no_rut rut, \n" +
			"CONCAT(\"(\", d.nombreDepartamento, \", \", m.nombreMunicipio, \") - \", c.nombre_comunidad) ubicacion, \n" +
			"j.nombre jac,\n" +
			"j.representante_legal presidente,\n" +
			"j.celular,\n" +
			"ie.descripcion evaluacion, ROUND(AVG(ida.calificacion), 2) puntaje, \n" +
			"ie.fecha_creacion fecha, ie.usuario_creacion encuestador\n" +
			"from ico_detalle_autoevaluacion ida \n" +
			"inner join ico_evaluacion ie on(ida.evaluacion_id = ie.id)\n" +
			"inner join jac j on(ie.jac_id = j.id)\n" +
			"left join comunidad c on(j.comunidad_id = c.id)\n" +
			"left join municipio m on(c.municipio_id = m.id)\n" +
			"left join departamento d on(m.departamento_id = d.id)\n" +
			"where j.id =:filter\n" +
			"group by ida.evaluacion_id  \n" +
			"order BY ie.id ASC ",
			nativeQuery=true)
	List<IcoEvaluacionProjection> filterIcosPorOrganizacion(@Param("filter") Long filter);

	@Query(value = "select \n" +
			"ie.id evaluacionId,\n" +
			"ie.jac_id jacId,\n" +
			"j.no_rut rut, \n" +
			"CONCAT(\"(\", d.nombreDepartamento, \", \", m.nombreMunicipio, \") - \", c.nombre_comunidad) ubicacion, \n" +
			"j.nombre jac,\n" +
			"j.representante_legal presidente,\n" +
			"j.celular,\n" +
			"ie.descripcion evaluacion, ROUND(AVG(ida.calificacion), 2) puntaje, \n" +
			"ie.fecha_creacion fecha, ie.usuario_creacion encuestador\n" +
			"from ico_detalle_autoevaluacion ida \n" +
			"inner join ico_evaluacion ie on(ida.evaluacion_id = ie.id)\n" +
			"inner join jac j on(ie.jac_id = j.id)\n" +
			"left join comunidad c on(j.comunidad_id = c.id)\n" +
			"left join municipio m on(c.municipio_id = m.id)\n" +
			"left join departamento d on(m.departamento_id = d.id)\n" +
			"where j.id =:filter\n" +
			"group by ida.evaluacion_id  \n" +
			"order BY ie.id DESC limit 1 ",
			nativeQuery=true)
	List<IcoEvaluacionProjection> filterIcoRecientePorOrganizacion(@Param("filter") Long filter);
}
