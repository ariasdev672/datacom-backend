package co.com.datacom.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.com.datacom.entity.Organizaciones;

@Repository
public interface IOrganizacionRepository extends JpaRepository<Organizaciones, Long> {
	
	@Query(value="SELECT o FROM Organizaciones o WHERE o.encuesta.id=:id")
    List<Organizaciones> findByEncuestaId(@Param("id") Long id);

}
