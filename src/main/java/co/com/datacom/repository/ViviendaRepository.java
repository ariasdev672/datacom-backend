package co.com.datacom.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.com.datacom.entity.Vivienda;

@Repository
public interface ViviendaRepository extends JpaRepository<Vivienda, Long> {
	
	@Query(value="SELECT v FROM Vivienda v WHERE v.municipioVivienda.id=:id")
    List<Vivienda> findByMunicipioId(@Param("id") Long id);
}
