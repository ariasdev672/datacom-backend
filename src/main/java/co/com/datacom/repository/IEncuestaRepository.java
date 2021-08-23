package co.com.datacom.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.com.datacom.dto.IAutoevaluacionDTO;
import co.com.datacom.dto.ITotalEncuestasPorDepartamento;
import co.com.datacom.dto.ITotalEncuestasPorModulosDTO;
import co.com.datacom.entity.Encuesta;

@Repository
public interface IEncuestaRepository extends JpaRepository<Encuesta, Long> {
	
	List<Encuesta> findAllByOrderByIdDesc();
	
	Page<Encuesta> findByEncuestaCerradaFalse(Pageable pageable);
	
	Page<Encuesta> findByEncuestaCerradaTrue(Pageable pageable);
	
	@Query(value = "select e.id, c.nombre_comunidad comunidad, j.no_rut rut, j.nombre organizacion, ROUND(AVG(ida.calificacion),2) calificacion, e.fecha_creacion fecha from datacom.ico_detalle_autoevaluacion ida\n"
			+ "inner join datacom.encuestas e on ida.encuesta_id = e.id\n"
			+ "inner join datacom.informacion_general ig on ig.encuesta_id = e.id\n"
			+ "inner join datacom.jac j on ig.jac_id = j.id\n"
			+ "inner join datacom.comunidad c on ig.comunidad_id = c.id \n"
			+ "where e.tipo_encuesta_id = :id\n"
			+ "GROUP BY ida.encuesta_id ",
			nativeQuery=true)
    List<IAutoevaluacionDTO> findByTipoEncuesta(@Param("id") Long id);
	
	@Query(value = "select title modulo, count(e.id) cant from tipo_encuestas te\n"
			+ "	left join encuestas e on(te.id = e.tipo_encuesta_id)\n"
			+ "	group by te.title ",
			nativeQuery=true)
	List<ITotalEncuestasPorModulosDTO> totalEncuestasPorModulo();
	
	
	
	@Query(value = "SELECT e.tipo_encuesta_id id, d.nombreDepartamento departamento, COUNT(*) cant FROM informacion_general ig\n"
			+ "	INNER JOIN encuestas e ON(e.id = ig.encuesta_id)\n"
			+ "	INNER JOIN municipio m ON(m.id = ig.id_municipio)\n"
			+ "	INNER JOIN departamento d ON(d.id = m.departamento_id)\n"
			+ "	WHERE e.tipo_encuesta_id = 3 AND e.encuesta_cerrada = 1\n"
			+ "	GROUP BY d.nombreDepartamento  ",
			nativeQuery=true)
	List<ITotalEncuestasPorDepartamento> encuestasPorDepartamento();

}
