package co.com.datacom.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.com.datacom.entity.IcoDetalleAutoevaluacion;

@Repository
public interface IIcoDetalleAutoevaluacionRepository extends JpaRepository<IcoDetalleAutoevaluacion, Long> {

	@Query(value="SELECT i FROM IcoDetalleAutoevaluacion i WHERE i.evaluacion.id=:id")
    List<IcoDetalleAutoevaluacion> findByEncuestaId(@Param("id") Long id);
	
}
