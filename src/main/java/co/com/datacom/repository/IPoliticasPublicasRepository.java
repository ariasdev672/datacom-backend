package co.com.datacom.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.com.datacom.entity.PoliticasPublicas;

@Repository
public interface IPoliticasPublicasRepository extends JpaRepository<PoliticasPublicas, Long> {
	
	@Query(value="SELECT p FROM PoliticasPublicas p WHERE p.encuesta.id=:id")
    List<PoliticasPublicas> findByEncuestaId(@Param("id") Long id);

}
