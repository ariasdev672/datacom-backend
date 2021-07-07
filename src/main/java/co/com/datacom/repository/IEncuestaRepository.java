package co.com.datacom.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.com.datacom.dto.IAutoevaluacionDTO;
import co.com.datacom.entity.Educacion;
import co.com.datacom.entity.Encuesta;

@Repository
public interface IEncuestaRepository extends JpaRepository<Encuesta, Long> {
	
	List<Encuesta> findAllByOrderByIdDesc();
	
	List<Encuesta> findByEncuestaCerradaFalse();
	
	List<Encuesta> findByEncuestaCerradaTrue();
	
	@Query(value = "select e.id, c.nombre_comunidad comunidad, j.no_rut rut, j.nombre organizacion, ROUND(AVG(ida.calificacion),2) calificacion, e.fecha_creacion fecha from datacom.ico_detalle_autoevaluacion ida\n"
			+ "inner join datacom.encuestas e on ida.encuesta_id = e.id\n"
			+ "inner join datacom.informacion_general ig on ig.encuesta_id = e.id\n"
			+ "inner join datacom.jac j on ig.jac_id = j.id\n"
			+ "inner join datacom.comunidad c on ig.comunidad_id = c.id \n"
			+ "where e.tipo_encuesta_id = :id\n"
			+ "GROUP BY ida.encuesta_id ",
			nativeQuery=true)
    List<IAutoevaluacionDTO> findByTipoEncuesta(@Param("id") Long id);

}
