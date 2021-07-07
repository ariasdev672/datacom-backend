package co.com.datacom.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.com.datacom.entity.Integrante;

@Repository
public interface IIntegranteRepository extends JpaRepository<Integrante, Long> {
	
	@Query(value="SELECT i FROM Integrante i WHERE i.encuesta.id=:id")
    List<Integrante> findByEncuestaId(@Param("id") Long id);

}
