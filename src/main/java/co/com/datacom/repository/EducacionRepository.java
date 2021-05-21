package co.com.datacom.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.com.datacom.entity.Educacion;

@Repository
public interface EducacionRepository extends JpaRepository<Educacion, Long> {
	
	@Query(value="SELECT e FROM Educacion e WHERE e.municipioEducacion.id=:id")
    List<Educacion> findByMunicipioId(@Param("id") Long id);
	
}
