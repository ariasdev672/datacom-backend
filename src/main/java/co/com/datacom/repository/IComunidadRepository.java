package co.com.datacom.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.com.datacom.entity.Comunidad;

@Repository
public interface IComunidadRepository extends JpaRepository<Comunidad, Long> {
	
	@Query(value="SELECT c FROM Comunidad c WHERE c.municipio.id=:id")
    List<Comunidad> findByMunicipio_Id(@Param("id") Long id);

}
