package co.com.datacom.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.com.datacom.entity.Educacion;
import co.com.datacom.entity.IndicadoresDeGestion;

@Repository
public interface IIndicadorGestionRepository extends JpaRepository<IndicadoresDeGestion, Long> {
	
	@Query(value="SELECT i FROM IndicadoresDeGestion i WHERE i.encuesta.id=:id")
    List<IndicadoresDeGestion> findByMunicipioId(@Param("id") Long id);

}
