package co.com.datacom.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.com.datacom.dto.IOrganizacionesRecientesDTO;
import co.com.datacom.entity.Organizaciones;

@Repository
public interface IOrganizacionRepository extends JpaRepository<Organizaciones, Long> {
	
	@Query(value="SELECT o FROM Organizaciones o WHERE o.encuesta.id=:id")
    List<Organizaciones> findByEncuestaId(@Param("id") Long id);
	
	@Query(value = "select o.id, m.nombreMunicipio municipio, o.nombre organizacion, o.telefono from organizaciones o\n"
			+ "inner join encuestas e on(e.id = o.encuesta_id)\n"
			+ "inner join informacion_general ig on(ig.encuesta_id = e.id)\n"
			+ "inner join municipio m on(ig.id_municipio = m.id)\n"
			+ "order by o.id DESC limit 15",
			nativeQuery=true)
	List<IOrganizacionesRecientesDTO> organizacionesRecientes();

}
