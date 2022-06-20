package co.com.datacom.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.com.datacom.entity.Finanza;

@Repository
public interface IFinanzaRepository extends JpaRepository<Finanza, Long> {
	
	@Query(value="SELECT f FROM Finanza f WHERE f.encuesta.id=:id")
    List<Finanza> findByEncuestaId(@Param("id") Long id);

}
