package co.com.datacom.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import co.com.datacom.entity.InstitucionesEducativas;

public interface InstitucionesEducativasRepository extends JpaRepository<InstitucionesEducativas, Long> {
	
	@Query(value="SELECT i FROM InstitucionesEducativas i WHERE i.encuesta.id=:id")
    List<InstitucionesEducativas> findByEncuestaId(@Param("id") Long id);
	
}
