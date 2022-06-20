package co.com.datacom.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.com.datacom.entity.AtencionPoblacionInfantil;

@Repository
public interface IAtencionPoblacionInfantilRepository extends JpaRepository<AtencionPoblacionInfantil, Long> {

	@Query(value="SELECT a FROM AtencionPoblacionInfantil a WHERE a.encuesta.id=:id")
    List<AtencionPoblacionInfantil> findByEncuestaId(@Param("id") Long id);
	
}
