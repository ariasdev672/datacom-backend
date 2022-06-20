package co.com.datacom.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.com.datacom.entity.Ecosistema;

@Repository
public interface IEcosistemaRepository extends JpaRepository<Ecosistema, Long> {
	
	@Query(value="SELECT e FROM Ecosistema e WHERE e.encuesta.id=:id")
    List<Ecosistema> findByEncuestaId(@Param("id") Long id);

}
