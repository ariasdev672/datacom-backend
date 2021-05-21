package co.com.datacom.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.com.datacom.entity.AdministracionPublica;

@Repository
public interface IAdministracionPublicaRepository extends JpaRepository<AdministracionPublica, Long> {
	
	@Query(value="SELECT a FROM AdministracionPublica a WHERE a.administracionPublicaMunicipio.id=:id")
    List<AdministracionPublica> findByMunicipioId(@Param("id") Long id);

}
