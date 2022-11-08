package co.com.datacom.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.com.datacom.entity.InfraestructuraPublica;

@Repository
public interface IInfraestructuraPublicaRepository extends JpaRepository<InfraestructuraPublica, Long> {
	
	@Query(value="SELECT i FROM InfraestructuraPublica i WHERE i.encuesta.id=:id")
    List<InfraestructuraPublica> findByEncuestaId(@Param("id") Long id);
	
}
