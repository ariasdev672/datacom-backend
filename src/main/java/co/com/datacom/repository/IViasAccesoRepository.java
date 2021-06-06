package co.com.datacom.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.com.datacom.entity.ViasAcceso;

@Repository
public interface IViasAccesoRepository extends JpaRepository<ViasAcceso, Long> {
	
	@Query(value="SELECT v FROM ViasAcceso v WHERE v.encuesta.id=:id")
    List<ViasAcceso> findByEncuestaId(@Param("id") Long id);

}
