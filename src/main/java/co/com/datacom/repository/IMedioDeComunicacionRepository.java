package co.com.datacom.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.com.datacom.entity.MediosDeComunicacion;

@Repository
public interface IMedioDeComunicacionRepository extends JpaRepository<MediosDeComunicacion, Long> {
	
	@Query(value="SELECT m FROM MediosDeComunicacion m WHERE m.encuesta.id=:id")
    List<MediosDeComunicacion> findByMunicipioId(@Param("id") Long id);

}
