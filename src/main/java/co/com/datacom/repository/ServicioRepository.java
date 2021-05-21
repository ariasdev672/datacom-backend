package co.com.datacom.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.com.datacom.entity.CoberturaEnServicios;

@Repository
public interface ServicioRepository extends JpaRepository<CoberturaEnServicios, Long> {
	
	@Query(value="SELECT c FROM CoberturaEnServicios c WHERE c.municipioCoberturaServicio.id=:id")
    List<CoberturaEnServicios> findByMunicipioId(@Param("id") Long id);
	
}
