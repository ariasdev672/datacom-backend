package co.com.datacom.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.com.datacom.entity.CalidadDeVida;

@Repository
public interface CalidadDeVidaRepository extends JpaRepository<CalidadDeVida, Long> {
	
	@Query(value="SELECT c FROM CalidadDeVida c WHERE c.municipio.id=:id")
    List<CalidadDeVida> findByMunicipioId(@Param("id") Long id);
	
}
