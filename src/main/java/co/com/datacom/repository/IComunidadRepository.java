package co.com.datacom.repository;

import java.util.List;

import co.com.datacom.dto.RangoEtareoDTO;
import co.com.datacom.dto.ViviendaListDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.com.datacom.entity.Comunidad;
import co.com.datacom.projections.ComunidadProjection;
import co.com.datacom.projections.EncuestaProjection;

@Repository
public interface IComunidadRepository extends JpaRepository<Comunidad, Long> {
	
	@Query(value="SELECT c FROM Comunidad c WHERE c.municipio.id=:id")
    List<Comunidad> findByMunicipio_Id(@Param("id") Long id);
	
	@Query(value = "select c.* from\n" + 
			"comunidad c where c.nombre_comunidad like %:filter% \n", 
			countQuery = "SELECT count(*) FROM comunidad where nombre_comunidad like %:filter%", 
			nativeQuery=true)
	Page<Comunidad> listarPaginados( @Param("filter") String filter, Pageable pageable);
	

	@Query(value = "select \n"
			+ "e.id\n"
			+ ", d.nombreDepartamento departamento\n"
			+ ", m.nombreMunicipio municipio\n"
			+ ", c.nombre_comunidad as comunidad\n"
			+ ", e.usuario_creacion as usuario\n"
			+ ", e.fecha_creacion as fecha\n"
			+ ", p.nombre as tipoEstudio \n"
			+ "from\n"
			+ "encuestas e \n"
			+ "left join informacion_general ig on(ig.encuesta_id = e.id)\n"
			+ "left join comunidad c on(ig.comunidad_id = c.id)\n"
			+ "left join municipio m on(c.municipio_id = m.id)\n"
			+ "left join departamento d on(m.departamento_id = d.id)\n"
			+ "left join parametro p on(p.id = e.tipo_estudio_id)\n"
			+ "where e.tipo_encuesta_id = 2 and (c.nombre_comunidad LIKE %:filter% or m.nombreMunicipio LIKE %:filter% or d.nombreDepartamento LIKE %:filter%)\n"
			+ "order BY e.id DESC", 
			countQuery = "select \n"
					+ " count(*)\n"
					+ "from\n"
					+ "encuestas e \n"
					+ "left join informacion_general ig on(ig.encuesta_id = e.id)\n"
					+ "left join comunidad c on(ig.comunidad_id = c.id)\n"
					+ "left join municipio m on(c.municipio_id = m.id)\n"
					+ "left join departamento d on(m.departamento_id = d.id)\n"
					+ "left join parametro p on(p.id = e.tipo_estudio_id)\n"
					+ "where e.tipo_encuesta_id = 2 and (c.nombre_comunidad LIKE %:filter% or m.nombreMunicipio LIKE %:filter% or d.nombreDepartamento LIKE %:filter%)", 
			nativeQuery=true)
	Page<ComunidadProjection> findByEncuestaComunidad(@Param("filter") String filter, Pageable pageable);

	@Query(value = "select \n" +
			"e.id\n" +
			", m.nombreMunicipio municipio\n" +
			", c.nombre_comunidad as comunidad\n" +
			", UPPER(CONCAT(iv.nombre, \" \", iv.primer_apellido)) jefe\n" +
			", iv.telefono \n" +
			"from\n" +
			"encuestas e \n" +
			"left join informacion_vivienda iv on (iv.encuesta_id = e.id)\n" +
			"left join informacion_general ig on(ig.encuesta_id = e.id)\n" +
			"left join comunidad c on(ig.comunidad_id = c.id)\n" +
			"left join municipio m on(c.municipio_id = m.id)\n" +
			"where e.tipo_encuesta_id = 1 and (iv.nombre like %:filter% or c.nombre_comunidad LIKE %:filter%)\n" +
			"order BY e.id DESC",
			countQuery = "select \n" +
					"count(*)\n" +
					"from\n" +
					"encuestas e \n" +
					"left join informacion_vivienda iv on (iv.encuesta_id = e.id)\n" +
					"left join informacion_general ig on(ig.encuesta_id = e.id)\n" +
					"left join comunidad c on(ig.comunidad_id = c.id)\n" +
					"left join municipio m on(c.municipio_id = m.id)\n" +
					"where e.tipo_encuesta_id = 1 and (iv.nombre like %:filter% or c.nombre_comunidad LIKE %:filter%)\n" +
					"order BY e.id DESC",
			nativeQuery=true)
	Page<ViviendaListDTO> findByEncuestaVivienda(@Param("filter") String filter, Pageable pageable);


	@Query(value = "SELECT\n" +
			"      CASE WHEN (ih.edad_al_encuestar BETWEEN 0 AND 6) THEN '1. De 0 a 6' ELSE\n" +
			"       \tCASE WHEN (ih.edad_al_encuestar BETWEEN 7 AND 11) THEN '2. De 7 a 11' ELSE\n" +
			"       \t\tCASE WHEN (ih.edad_al_encuestar BETWEEN 12 AND 17) THEN '3. De 12 a 17' ELSE\n" +
			"       \t\t\tCASE WHEN (ih.edad_al_encuestar BETWEEN 18 AND 44) THEN '4. De 18 a 44' ELSE\n" +
			"       \t\t\t\tCASE WHEN (ih.edad_al_encuestar BETWEEN 45 AND 69) THEN '5. De 45 a 69' ELSE\n" +
			"       \t\t\t\t\tCASE WHEN (ih.edad_al_encuestar >= 70) THEN '6. De 70 o más'\n" +
			"       \t\t\t\t\tEND \n" +
			"  \t\t\t\t\tEND \n" +
			"\t\t\t\tEND \n" +
			"         \tEND\n" +
			"        END\n" +
			"      END rango,\n" +
			"     COUNT(*) total\n" +
			"   FROM integrantes_hogar ih \n" +
			"   inner join informacion_general ig on (ig.encuesta_id = ih.encuesta_id)\n" +
			"inner join comunidad c on (ig.comunidad_id = c.id)\n" +
			"inner join municipio m on (c.municipio_id = m.id)\n" +
			"inner join departamento d on (m.departamento_id = d.id)\n" +
			"where c.id = :filter\n" +
			"GROUP BY rango;",
			nativeQuery=true)
	List<RangoEtareoDTO> poblacionEtarea(@Param("filter") Long comunidadID);
	

}
